package com.nikhil.utils;

import io.restassured.response.Response;

public class JsonUtility {

    public static String getValue(Response response, String key) {
        return response.jsonPath().getString(key);
    }

    public static int getIntValue(Response response, String key) {
        return response.jsonPath().getInt(key);
    }

    public static boolean hasKey(Response response, String key) {
        return response.jsonPath().getMap("$").containsKey(key);
    }
}