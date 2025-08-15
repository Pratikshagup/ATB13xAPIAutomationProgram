package org.example.ex03_AllureReports;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class APITesting_Lab05Testcase {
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

    @Test
    public void testcase02_pincode_invalid(){
        pincode = "$";
        RestAssured.given()
                .baseUri("https://api.zippopotam.us")
                .basePath("/IN/" +pincode)
                .when()
                .get()
                .then().log().all().statusCode(404);
    }

    @Test
   public void testcase03_pincode_invalid(){
       pincode = " ";
       RestAssured.given()
               .baseUri("https://api.zippopotam.us")
               .basePath("/IN/" +pincode)
               .when()
               .get()
               .then().log().all().statusCode(404);
   }



}
