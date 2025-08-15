package org.example.ex01_RABasics;

import io.restassured.RestAssured;

import java.util.Scanner;

public class APItesting_Lab01 {
    public static void main(String[] args) {
        //Gherkin Syntax
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a pincode: ");
        String pincode = sc.next();

        RestAssured.given()
                .baseUri("https://api.zippopotam.us/")
                .basePath("/IN/" +pincode)
                .when()
                .get()
                .then().log().all().statusCode(200);
    }
}
