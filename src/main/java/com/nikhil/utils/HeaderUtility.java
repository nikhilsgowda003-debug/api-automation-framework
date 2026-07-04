package com.nikhil.utils;

import io.restassured.response.Response;
import org.testng.Assert;

public class HeaderUtility {

    public static void validateHeader(Response response, String headerName) {

        String value = response.getHeader(headerName);

        Assert.assertNotNull(value, "Header not found : " + headerName);

        System.out.println(headerName + " : " + value);
    }

    public static void validateHeaderValue(Response response,
                                           String headerName,
                                           String expectedValue) {

        Assert.assertEquals(
                response.getHeader(headerName),
                expectedValue
        );
    }
}