package org.example.ex05_TestngExamples;

import org.testng.Assert;
import org.testng.annotations.Test;

public class APITesting_Enabled {
    @Test
    public void test01(){
        Assert.assertTrue(true);
    }

    @Test(enabled = false) //this will not be executed
    public void test02(){
        Assert.assertTrue(true);
    }
    @Test
    public void test03(){
        Assert.assertTrue(true);
    }

}
