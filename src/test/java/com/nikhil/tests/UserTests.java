package com.nikhil.tests;

import com.nikhil.base.BaseTest;
import com.nikhil.constants.APIConstants;
import com.nikhil.dataprovider.ExcelDataProvider;
import com.nikhil.endpoints.Routes;
import com.nikhil.payload.UserPayload;
import com.nikhil.utils.LoggerUtility;
import com.nikhil.utils.RequestSpecificationBuilder;
import com.nikhil.utils.ResponseSpecificationBuilder;
import com.nikhil.utils.TestData;
//import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UserTests extends BaseTest {

    @Test(priority = 1)
    public void getAllPostsTest() {

        LoggerUtility.logger.info("GET All Posts Test Started");

        Response response = given()
                .spec(RequestSpecificationBuilder.getRequestSpecification())
        .when()
                .get(Routes.GET_ALL_POSTS);

        response.then()
                .spec(ResponseSpecificationBuilder.getResponseSpecification(APIConstants.STATUS_OK))
                .log().all();

        LoggerUtility.logger.info("GET All Posts Test Completed");
    }

    @Test(priority = 2, dataProvider = "userData", dataProviderClass = ExcelDataProvider.class)
public void createPostTest(String title, String body, String userId) {

    UserPayload payload = new UserPayload();
    payload.setTitle(title);
    payload.setBody(body);
    payload.setUserId(Integer.parseInt(userId));

    Response response =
            given()
                    .spec(RequestSpecificationBuilder.getRequestSpecification())
                    .body(payload)

            .when()
                    .post(Routes.CREATE_POST);
        TestData.postId = response.jsonPath().getInt("id");
        
    response.then()
            //.spec(ResponseSpecificationBuilder.getResponseSpecification(APIConstants.STATUS_CREATED))
            .statusCode(201)
            .log().all();

    System.out.println("Created Post : " + title);
}

    @Test(priority = 3)
public void updatePostTest() {

    UserPayload payload = new UserPayload();
    payload.setTitle("Updated Title");
    payload.setBody("Updated Body");
    payload.setUserId(1);

    Response response =
            given()
                    .spec(RequestSpecificationBuilder.getRequestSpecification())
                    .pathParam("id", TestData.postId)
                    .body(payload)

            .when()
                    .put(Routes.UPDATE_POST);

    response.then().log().all();
}

    @Test(priority = 4)
public void patchPostTest() {

    String payload = """
            {
                "title":"Patched Title"
            }
            """;

    Response response =
            given()
                    .spec(RequestSpecificationBuilder.getRequestSpecification())
                    .pathParam("id", TestData.postId)
                    .body(payload)

            .when()
                    .patch(Routes.PATCH_POST);

    response.then()
            .spec(ResponseSpecificationBuilder.getResponseSpecification(APIConstants.STATUS_OK))
            .log().all();
}

    @Test(priority = 5)
public void deletePostTest() {

    Response response =
            given()
                    .spec(RequestSpecificationBuilder.getRequestSpecification())
                    .pathParam("id", TestData.postId)

            .when()
                    .delete(Routes.DELETE_POST);

    response.then()
            .spec(ResponseSpecificationBuilder.getResponseSpecification(APIConstants.STATUS_OK))
            .log().all();
}
}