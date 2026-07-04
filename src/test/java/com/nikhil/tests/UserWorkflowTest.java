package com.nikhil.tests;

import com.nikhil.endpoints.Routes;
import com.nikhil.payload.UserPayload;
import com.nikhil.utils.FakerUtility;
import com.nikhil.utils.RequestSpecificationBuilder;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UserWorkflowTest {

    private int postId;

    @Test(priority = 1)
    public void createPost() {

        UserPayload payload = new UserPayload();
        payload.setTitle(FakerUtility.getTitle());
        payload.setBody(FakerUtility.getBody());
        payload.setUserId(FakerUtility.getUserId());

        Response response =
                given()
                        .spec(RequestSpecificationBuilder.getRequestSpecification())
                        .body(payload)

                .when()
                        .post(Routes.CREATE_POST);

        response.then()
                .statusCode(201)
                .log().all();

        postId = response.jsonPath().getInt("id");

        Assert.assertTrue(postId > 0);

        System.out.println("Created Post ID : " + postId);
    }

    @Test(priority = 2, dependsOnMethods = "createPost")
    public void getPost() {

        Response response =
                given()
                        .spec(RequestSpecificationBuilder.getRequestSpecification())
                        .pathParam("id", postId)

                .when()
                        .get(Routes.GET_POST);

        response.then()
                .statusCode(200)
                .log().all();

        Assert.assertEquals(response.jsonPath().getInt("id"), postId);
    }

    @Test(priority = 3, dependsOnMethods = "getPost")
    public void updatePost() {

        UserPayload payload = new UserPayload();
        payload.setTitle(FakerUtility.getTitle());
        payload.setBody(FakerUtility.getBody());
        payload.setUserId(FakerUtility.getUserId());

        Response response =
                given()
                        .spec(RequestSpecificationBuilder.getRequestSpecification())
                        .pathParam("id", postId)
                        .body(payload)

                .when()
                        .put(Routes.UPDATE_POST);

        response.then()
                .statusCode(200)
                .log().all();
    }

    @Test(priority = 4, dependsOnMethods = "updatePost")
    public void patchPost() {

        UserPayload payload = new UserPayload();
        payload.setTitle(FakerUtility.getTitle());

        Response response =
                given()
                        .spec(RequestSpecificationBuilder.getRequestSpecification())
                        .pathParam("id", postId)
                        .body(payload)

                .when()
                        .patch(Routes.PATCH_POST);

        response.then()
                .statusCode(200)
                .log().all();
    }

    @Test(priority = 5, dependsOnMethods = "patchPost")
    public void deletePost() {

        Response response =
                given()
                        .spec(RequestSpecificationBuilder.getRequestSpecification())
                        .pathParam("id", postId)

                .when()
                        .delete(Routes.DELETE_POST);

        response.then()
                .statusCode(200)
                .log().all();
    }
}