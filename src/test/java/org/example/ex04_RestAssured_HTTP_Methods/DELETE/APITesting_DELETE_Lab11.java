package org.example.ex04_RestAssured_HTTP_Methods.DELETE;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class APITesting_DELETE_Lab11 {
    RequestSpecification r; //pre request ie given
    Response response; //making the request ie when
    ValidatableResponse vr;

    @Test
    public void test_delete() {

        String bookingid ="20";
        String token = "690a818c31df57a";

        r = RestAssured.given();
        r.baseUri("https://restful-booker.herokuapp.com");
        r.basePath("/booking/" +bookingid);
        r.contentType(ContentType.JSON);
        //r.header("Cookie","token =" +token);
        r.cookie("token", token);


        //When Part
        response = r.when().log().all().delete();

        //Then Part
        vr = response.then().log().all();
        vr.statusCode(201);
    }

}
