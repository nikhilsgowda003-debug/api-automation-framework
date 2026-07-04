package com.nikhil.utils;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;

public class ResponseSpecificationBuilder {

    public static ResponseSpecification getResponseSpecification(int statusCode) {

        return new ResponseSpecBuilder()
                .expectStatusCode(statusCode)
                .build();
    }
}