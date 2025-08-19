package org.example.ex04_RestAssured_HTTP_Methods.GET;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class APITesting_Lab06_BBDstyle {
    String pincode;
    @Test
    public void testcase01_pincode_valid(){
        pincode = "282004";

        RestAssured.given()
                .baseUri("https://api.zippopotam.us")
                .basePath("/IN/" +pincode)
                .when()
                .get()
                .then().log().all().statusCode(200);
    }

}
