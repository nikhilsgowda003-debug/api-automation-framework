package com.nikhil.utils;

import io.restassured.response.Response;
import org.testng.Assert;

public class ResponseBodyUtility {

    public static void validateContains(Response response, String text) {

        Assert.assertTrue(
                response.getBody().asString().contains(text),
                "Response does not contain : " + text
        );

        System.out.println("Verified : " + text);
    }

    public static void validateNotNull(Response response) {

        Assert.assertNotNull(
                response.getBody().asString(),
                "Response Body is Null"
        );
    }
}