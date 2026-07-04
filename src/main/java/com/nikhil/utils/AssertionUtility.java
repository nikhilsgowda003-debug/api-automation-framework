package com.nikhil.utils;

import io.restassured.response.Response;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class AssertionUtility {

    public static void verifyStatusCode(Response response, int expectedStatusCode) {
        assertEquals(response.getStatusCode(), expectedStatusCode);
    }

    public static void verifyResponseTime(Response response, long maxTime) {
        assertTrue(response.getTime() < maxTime,
                "Response Time is Greater than " + maxTime + " ms");
    }

    public static void verifyHeader(Response response, String headerName) {
        assertTrue(response.getHeaders().hasHeaderWithName(headerName),
                "Header Not Found : " + headerName);
    }

    public static void verifyBodyContains(Response response, String value) {
        assertTrue(response.asPrettyString().contains(value),
                "Response Body Does Not Contain : " + value);
    }
}