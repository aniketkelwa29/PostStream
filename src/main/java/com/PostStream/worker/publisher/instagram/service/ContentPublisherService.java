package com.PostStream.worker.publisher.instagram.service;

import com.PostStream.auth.client.InstagramGraphClient;
import com.PostStream.auth.model.SocialAccount;
import com.PostStream.auth.service.InstagramAuthService;
import com.PostStream.notification.service.NotificationService;
import com.PostStream.posts.enums.PostStatus;
import com.PostStream.posts.model.Post;
import com.PostStream.posts.service.PostService;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.util.http.parser.MediaType;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class ContentPublisherService {
    private final PostService postService;
    private final InstagramAuthService instagramAuthService;
    private final InstagramGraphClient instagramGraphClient;
  private final NotificationService notificationService;
    public String publishPost(String postId){
Post post =postService.getPostById(postId).orElseThrow(()->new IllegalArgumentException("page not found "+postId));

if(post.getStatus() == PostStatus.COMPLETED){
    throw new IllegalStateException("The content has already been published");
}
if(post.getStatus() != PostStatus.PENDING){
    throw new IllegalStateException("Only the pending posts can be published");
}

        List<String>platforms =post.getPlatform();
boolean targetsInstagram = platforms!=null
        && platforms.stream()
        .anyMatch(platform ->
                platform!=null &&"INSTAGRAM"
                        .equalsIgnoreCase(platform.trim()
                        )
        );
if(!targetsInstagram){throw new IllegalStateException("The post is not configured for INSTAGRAM");}

    List<String>mediaUrls = post.getMediaUrls();

    if(mediaUrls == null ||mediaUrls.size()!=1){
throw new IllegalArgumentException("Instagram currently requires exaclty one media URL");

    }
String mediaUrl = mediaUrls.get(0);
    if(mediaUrl == null || mediaUrl.isBlank())
    {
        throw new IllegalArgumentException("The media Url cannot be empty");

    }
    validatePublicMediaUrl(mediaUrl);

  SocialAccount account = instagramAuthService.getConnectedInstagramAccount(post.getUserId());
  String instagramUserId = account.getUserAccountId();
  String accessToken = account.getAccessToken();

  if(instagramUserId ==null || instagramUserId.isBlank() ){
      throw new IllegalArgumentException("Instagram userId is missing");
  }
  if(accessToken == null || accessToken.isBlank()){
      throw new IllegalArgumentException("Instagram Access Token is missing ");
  }
  MediaType mediaType = determineMediaType(mediaUrl);
  String containerId;
    if(mediaType == MediaType.VIDEO){
        containerId = instagramGraphClient.createReelContainer(instagramUserId,mediaUrl,post.getContent(),accessToken);

        waitUntilReady(containerId,accessToken);

    }
    else{
        containerId = instagramGraphClient.createImageContainer(instagramUserId,mediaUrl,post.getContent(),accessToken);
    }
    if(containerId == null || containerId.isBlank()){
        throw new IllegalStateException("Instagram did not return a media container ID");
    }

    String instagramMediaId = instagramGraphClient.publishContainer( instagramUserId,containerId,accessToken);
if(instagramMediaId == null || instagramMediaId.isBlank()){
    throw new IllegalStateException("Instagram did not return a published media Id");
}
postService.updatePostStatus(postId,PostStatus.COMPLETED);
notificationService.notifyPostPublished(post.getUserId(),postId);
return " post Published Successfully. Instagram Media Id :  " +instagramMediaId;

    }
    private void validatePublicMediaUrl(String mediaUrl){
        try{
            URI uri = URI.create(mediaUrl);
            String  scheme = uri.getScheme();
            if(uri.isAbsolute()||
                    !(scheme.equalsIgnoreCase("https")
                            ||scheme.equalsIgnoreCase("http"))
                    ||uri.getHost()==null){
                throw new IllegalArgumentException("Media must have an valide media Url with HTTP or HTTPS ");
            }}
            catch(IllegalArgumentException e){
            throw new IllegalArgumentException("Invalid media Url : "+mediaUrl,e);
            }

    }
    private MediaType determineMediaType( String mediaUrl){
        String url = mediaUrl.toLowerCase(Locale.ROOT);
        if(url.contains("/video/upload/")){
            return MediaType.VIDEO;

        }
        if(url.contains("/image/upload/")){
            return MediaType.IMAGE;
        }

        String path;
        try{
            path = URI.create(mediaUrl).getPath();

        }
        catch(IllegalArgumentException e){
            throw new IllegalArgumentException("Unable to determine media type"+e );
        }
        if(path == null){
            throw new IllegalArgumentException("Unable to determine the media type from the url");

        }
        path  = path.toLowerCase(Locale.ROOT);
        if(path.endsWith(".mp4")||path.endsWith(".mov")){
            return MediaType.VIDEO;
        }
        if(path.endsWith(".jpg")||path.endsWith(".jpeg")||path.endsWith(".png")){
            return MediaType.IMAGE;
        }
        throw new IllegalArgumentException("unsupported or unknown media type "+
                "use a supported image or video url");
    }

    private void waitUntilReady(String containerId,String accessToken)
    {
      int maxAttempts =12;
      long delayMillis = 5000;
      for(int attempt =0; attempt<maxAttempts;attempt++){
          String status = instagramGraphClient.getContainerStatus(containerId,accessToken);
          if("FINISHED".equalsIgnoreCase(status)){
              return;
          }
          if("ERROR".equalsIgnoreCase(status)||"EXPIRED".equalsIgnoreCase(status)){
           throw new IllegalStateException("instagram media processing failed. Status : "+status);
          }
          if(!"IN_PROGRESS".equalsIgnoreCase(status)&& !"PENDING".equalsIgnoreCase(status)){
              throw new IllegalArgumentException("Unexpected Instagram Processing status : "+status);
          }
           if(attempt<maxAttempts-1){
               try{
                   Thread.sleep(delayMillis);
               }
               catch (InterruptedException e){
                   Thread.currentThread().interrupt();
                   throw new IllegalStateException("Interrupted while waiting for Instagram processing ",e);
               }
           }
      }
      throw new IllegalStateException("Instagram is still processing the video the container may checked before retrying : ");


    }
    private enum MediaType{
        IMAGE,
        VIDEO
    }
}
