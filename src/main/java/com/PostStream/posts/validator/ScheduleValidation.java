package com.PostStream.posts.validator;

import com.PostStream.posts.model.Post;

import java.time.LocalDateTime;

public class ScheduleValidation {

    public void checkSchedulerValidity(Post post)
    {
        LocalDateTime scheduledTime  = post.getPostGenerationTime();
            LocalDateTime now =  LocalDateTime.now();
        LocalDateTime minTime =  now.plusMinutes(15);
        LocalDateTime maxTime = now.plusDays(61);

        if(scheduledTime.isBefore(minTime))
        {
                 throw new IllegalArgumentException(    "Scheduled time must be at least 15 minutes from now.");
        }
        else if(scheduledTime.isAfter(maxTime))
        {
            throw new IllegalArgumentException("Scheduled time cannot be more than 61 days in the future. ");
        }
    }
}
