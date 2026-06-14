package com.PostStream.posts.validator;

import com.PostStream.posts.dto.Platform;
import com.PostStream.posts.dto.Postdto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PlatformValidation {

    public void checkPlatformValidity(Postdto dto)
    {
        List<String> input = dto.getPlatform();

        for (String platform : input)
        {
            try
            {
                Platform.valueOf(platform.toUpperCase());

            }
            catch (Exception e)
            {
                throw new RuntimeException("platforms does not supported");
            }
        }

    }
}