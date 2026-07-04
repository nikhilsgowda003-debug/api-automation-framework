package com.nikhil.base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
//import com.nikhil.endpoints.Routes;
import com.nikhil.utils.ConfigReader;

public class BaseTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = ConfigReader.getProperty("base.url");
    }
}