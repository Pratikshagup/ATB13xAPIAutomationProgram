package org.example.ex05_TestngExamples;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class APITesting_Parameters {
@Parameters("browser")
@Test
    public void demo(String value){
        if (value.equalsIgnoreCase("chrome")){
            System.out.println("Running in Chrome browser");
        }
        if (value.equalsIgnoreCase("firefox")){
            System.out.println("Running in Firefox browser");
        }
    }
}
