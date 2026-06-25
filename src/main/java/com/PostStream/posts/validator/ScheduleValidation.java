package com.PostStream.posts.validator;

import com.PostStream.posts.dto.Postdto;
import com.PostStream.posts.exception.InvalidPostException;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;
@Component
public class ScheduleValidation {

    public void checkSchedulerValidity(Postdto postdto)
    {
        LocalDateTime scheduledTime  = postdto.getPostGenerationTime();
            LocalDateTime now =  LocalDateTime.now(ZoneId.of("Asia/Kolkata"));
        LocalDateTime minTime =  now.plusMinutes(15);
        LocalDateTime maxTime = now.plusDays(61);

        if(scheduledTime.isBefore(minTime))
        {
                 throw new InvalidPostException("Scheduled time must be at least 15 minutes from now.");
        }
        else if(scheduledTime.isAfter(maxTime))
        {
            throw new InvalidPostException("Scheduled time cannot be more than 61 days in the future. ");
        }
    }
}
