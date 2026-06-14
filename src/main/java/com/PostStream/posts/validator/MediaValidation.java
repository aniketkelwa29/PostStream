package com.PostStream.posts.validator;

import com.PostStream.posts.dto.Postdto;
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
            throw new RuntimeException("File can not be Empty");
        }
        String type = file.getContentType();
        if (type == null)
        {
            throw new RuntimeException("Invalid File");
        }

        if (type.startsWith("image"))
        {
            if (file.getSize() > maxImageSize)
            {
                throw new RuntimeException("Image File is too large ");
            }
        }
        else if (type.startsWith("video"))
        {
            if (file.getSize() > maxVideoSize)
            {
                throw new RuntimeException("Video file is too large ");
            }
        }
        else
        {
            throw new RuntimeException("unsupported media type ");
        }

    }
}
