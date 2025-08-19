package org.example.ex04_RestAssured_HTTP_Methods.GET;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.Validatable;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class APITesting_Lab06_NonBDDstyle {
    RequestSpecification r; //pre request ie given
    Response response; //making the request ie when
    ValidatableResponse vr; //post request ie then
    String pincode;

    @Test
    public void test_GET_NonBDD(){
        pincode = "282002";
        //Given part
        r = RestAssured.given();
        r.baseUri("https://api.zippopotam.us");
        r.basePath("/IN/" +pincode);

        //When Part
        response = r.when().log().all().get();

        //Then Part
        vr = response.then().log().all();
        vr.statusCode(200);
    }

    @Test
    public void test_GET_NonBDD_Negative(){
        pincode = "@";
        //Given part
        r = RestAssured.given();
        r.baseUri("https://api.zippopotam.us");
        r.basePath("/IN/" +pincode);

        //When Part
        response = r.when().log().all().get();

        //Then Part
        vr = response.then().log().all();
        vr.statusCode(404);
    }
}
