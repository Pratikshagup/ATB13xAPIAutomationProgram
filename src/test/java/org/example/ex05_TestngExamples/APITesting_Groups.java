package org.example.ex05_TestngExamples;

import org.testng.Assert;
import org.testng.annotations.Test;

public class APITesting_Groups {
    // All regression tc
    @Test (groups ={"reg","Sanity"})
    public void test_Sanity(){
        System.out.println("Sanity suite");
        Assert.assertTrue(true);
    }
    @Test(groups ={"reg"})
    public void test_Reg(){
        System.out.println("Regression suite");
        Assert.assertTrue(true);
    }
    @Test(groups ={"Smoke","reg"})
    public void test_Smoke(){
        System.out.println("Smoke suite");
        Assert.assertTrue(true);
    }
}
