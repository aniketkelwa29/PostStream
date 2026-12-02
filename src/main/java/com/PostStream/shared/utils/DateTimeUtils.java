package com.PostStream.shared.utils;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public final class DateTimeUtils {

    private DateTimeUtils() {}

    public static LocalDateTime nowUtc() {

        return LocalDateTime.now(
                ZoneId.of("UTC")
        );
    }

    public static ZonedDateTime convertToZone(
            LocalDateTime dateTime,
            String zone) {

        return dateTime
                .atZone(ZoneId.of("UTC"))
                .withZoneSameInstant(
                        ZoneId.of(zone)
                );
    }
}