package org.example.ex05_TestngExamples;

import org.testng.annotations.Test;

public class APITesting_SoftvsHard {
    @Test
    public void login(){
        //might fail
    }

    @Test(dependsOnMethods = "login")//hard dependency
    public void placeOrder(){
        //runs only if login passes
    }

    @Test(dependsOnMethods = "login",alwaysRun =true) //soft dependency
    public void closeBrowser(){
        //runs even if login fails
    }
}
