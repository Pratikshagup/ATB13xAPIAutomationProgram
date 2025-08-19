package org.example.ex05_TestngExamples;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class APITesting_BeforeTest {
    /*
    PUT method
    1. get Token
    2. get bookingid
    3. test method - test_put
    4. close all things
     */

    @BeforeTest
    public void getToken(){
        System.out.println("get a token");
    }

    @BeforeTest
    public void getBookingID(){
        System.out.println("get booking ID");
    }

    @Test
    public void test_PUT(){
        System.out.println("PUT request done");
    }
    @AfterTest
    public void closeAllThings(){
        System.out.println("After Test");
    }

}
