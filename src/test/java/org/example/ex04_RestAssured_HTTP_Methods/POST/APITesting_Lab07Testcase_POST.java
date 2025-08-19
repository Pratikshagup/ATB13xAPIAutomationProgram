package org.example.ex04_RestAssured_HTTP_Methods.POST;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.parsing.Parser.JSON;

public class APITesting_Lab07Testcase_POST {
    RequestSpecification r; //pre request ie given
    Response response; //making the request ie when
    ValidatableResponse vr;

    @Test
    public void test_POST_CreateToken(){
        String payload = "{\n" +
                "    \"username\" : \"admin\",\n" +
                "    \"password\" : \"password123\"\n" +
                "}";

        r = RestAssured.given();
        r.baseUri("https://restful-booker.herokuapp.com");
        r.basePath("/auth");
        r.contentType(ContentType.JSON);
        r.header("Content-length","1000");
        //r.auth().basic();

        r.body(payload).log().all();

        //When Part
        response = r.when().log().all().post();

        //Then Part
        vr = response.then().log().all();
        vr.statusCode(200);

        //verification of response data
    }
}
