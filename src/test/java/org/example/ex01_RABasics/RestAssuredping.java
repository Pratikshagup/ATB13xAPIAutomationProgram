package org.example.ex01_RABasics;

import io.restassured.RestAssured;

public class RestAssuredping {
    public static void main(String[] args) {
        RestAssured.given().baseUri("https://restful-booker.herokuapp.com")
        .basePath("/ping")
                .when().log().all().get()
                .then().log().all().statusCode(201);
    }
}
