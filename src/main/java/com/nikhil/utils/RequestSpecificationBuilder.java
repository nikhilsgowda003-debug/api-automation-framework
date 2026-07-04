package com.nikhil.utils;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;

import java.io.FileOutputStream;
import java.io.PrintStream;

public class RequestSpecificationBuilder {

    public static RequestSpecification getRequestSpecification() {

        try {

            PrintStream log = new PrintStream(
                    new FileOutputStream("logs/APIAutomation.log", true));

            return new RequestSpecBuilder()
                    .setBaseUri(ConfigReader.getProperty("base.url"))
                    .setContentType("application/json")
                    .addFilter(new RequestLoggingFilter(log))
                    .addFilter(new ResponseLoggingFilter(log))
                    .build();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}