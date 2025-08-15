package org.example.ex02_RAConcepts;

import io.restassured.RestAssured;

public class APITesting_multipletc {
    public static void main(String[] args) {

        String pincode = "282004";

        RestAssured.given()
                .baseUri("https://api.zippopotam.us")
                .basePath("/IN/" +pincode)
                .when()
                .get()
                .then().log().all().statusCode(200);

        pincode = "$";
        RestAssured.given()
                .baseUri("https://api.zippopotam.us")
                .basePath("/IN/" +pincode)
                .when()
                .get()
                .then().log().all().statusCode(404);

        pincode = " ";
        RestAssured.given()
                .baseUri("https://api.zippopotam.us")
                .basePath("/IN/" +pincode)
                .when()
                .get()
                .then().log().all().statusCode(404);
    }
}
