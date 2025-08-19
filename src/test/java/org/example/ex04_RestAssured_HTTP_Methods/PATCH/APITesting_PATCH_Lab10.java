package org.example.ex04_RestAssured_HTTP_Methods.PATCH;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class APITesting_PATCH_Lab10 {
    RequestSpecification r; //pre request ie given
    Response response; //making the request ie when
    ValidatableResponse vr;

    @Test
    public void test_PATCH_update() {

        String bookingid ="20";
        String token = "5194b3a37f3adb2";
        String payload = "{\n" +
                "    \"firstname\" : \"Pratiksha\",\n" +
                "    \"lastname\" : \"Gupta\"\n" +
                "}";

        r = RestAssured.given();
        r.baseUri("https://restful-booker.herokuapp.com");
        r.basePath("/booking/" +bookingid);
        r.contentType(ContentType.JSON);
        //r.header("Cookie","token =" +token);
        r.cookie("token", token);
        r.body(payload).log().all();

        //When Part
        response = r.when().log().all().patch();

        //Then Part
        vr = response.then().log().all();
        vr.statusCode(200);
    }

}
