package com.PostStream.posts.validator;

import com.PostStream.posts.dto.Postdto;
import com.PostStream.posts.exception.InvalidPostException;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class MediaValidation
{

    public void checkMediaValidity(MultipartFile file)
    {

         long maxImageSize = 1024 * 1024 * 10;
         long maxVideoSize = 1024 * 1024 * 100;
        if (file.isEmpty())
        {
            throw new InvalidPostException("File can not be Empty");
        }
        String type = file.getContentType();
        if (type == null)
        {
            throw new InvalidPostException("Invalid File");
        }

        if (type.startsWith("image"))
        {
            if (file.getSize() > maxImageSize)
            {
                throw new InvalidPostException("Image File is too large ");
            }
        }
        else if (type.startsWith("video"))
        {
            if (file.getSize() > maxVideoSize)
            {
                throw new InvalidPostException("Video file is too large ");
            }
        }
        else
        {
            throw new InvalidPostException("unsupported media type ");
        }

    }
}
