package org.example.ex04_RestAssured_HTTP_Methods.PUT;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class APITesting_Lab09_PUT {
    RequestSpecification r; //pre request ie given
    Response response; //making the request ie when
    ValidatableResponse vr;

    @Test
    public void test_PUT_update() {

        String bookingid ="956";
        String token = "42c2bb79dc0c56c";
        String payload = "{\n" +
                "    \"firstname\" : \"James\",\n" +
                "    \"lastname\" : \"Brown\",\n" +
                "    \"totalprice\" : 111,\n" +
                "    \"depositpaid\" : true,\n" +
                "    \"bookingdates\" : {\n" +
                "        \"checkin\" : \"2018-01-01\",\n" +
                "        \"checkout\" : \"2019-01-01\"\n" +
                "    },\n" +
                "    \"additionalneeds\" : \"Breakfast\"\n" +
                "}";

        r = RestAssured.given();
        r.baseUri("https://restful-booker.herokuapp.com");
        r.basePath("/booking/" +bookingid);
        r.contentType(ContentType.JSON);
        //r.header("Cookie","token =" +token);
        r.cookie("token", token);
        r.body(payload).log().all();

        //When Part
        response = r.when().log().all().put();

        //Then Part
        vr = response.then().log().all();
        vr.statusCode(200);
    }

}
