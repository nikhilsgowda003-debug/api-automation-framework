package com.nikhil.utils;

import java.io.File;

public class FileUtility {

    public static boolean fileExists(String path) {
        return new File(path).exists();
    }

    public static long getFileSize(String path) {
        return new File(path).length();
    }

    public static String getAbsolutePath(String path) {
        return new File(path).getAbsolutePath();
    }
}