package com.nikhil.utils;

import io.restassured.response.Response;
import org.testng.Assert;

public class ResponseTimeUtility {

    public static void validateResponseTime(Response response, long maxTimeInMillis) {

        long responseTime = response.getTime();

        Assert.assertTrue(
                responseTime <= maxTimeInMillis,
                "Response Time is " + responseTime + " ms"
        );

        System.out.println("Response Time : " + responseTime + " ms");
    }
}