package com.nikhil.utils;

import io.restassured.response.Response;
import org.testng.Assert;

public class StatusCodeUtility {

    public static void validateStatusCode(Response response, int expectedStatusCode) {

        Assert.assertEquals(
                response.getStatusCode(),
                expectedStatusCode,
                "Status Code Mismatch"
        );

        System.out.println("Status Code : " + response.getStatusCode());
    }

    public static void validateSuccess(Response response) {
        validateStatusCode(response, 200);
    }

    public static void validateCreated(Response response) {
        validateStatusCode(response, 201);
    }
}