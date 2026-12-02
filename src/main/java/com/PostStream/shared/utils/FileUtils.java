package com.PostStream.shared.utils;

import java.util.Locale;

public final class FileUtils {

    private FileUtils() {}

    public static String getExtension(
            String filename) {

        if (filename == null || filename.isBlank()) {
            return "";
        }

        int index = filename.lastIndexOf('.');

        if (index < 0 || index == filename.length() - 1) {
            return "";
        }

        return filename.substring(index + 1)
                .toLowerCase(Locale.ROOT);
    }
}