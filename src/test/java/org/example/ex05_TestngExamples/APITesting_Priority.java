package org.example.ex05_TestngExamples;

import org.testng.annotations.Test;

public class APITesting_Priority {
    @Test(priority = 4)
    public void test_t1(){
        System.out.println("TestCase 1"); //Order is negative then zero positive
    }
    @Test(priority = 2)
    public void test_t2(){
        System.out.println("TestCase 2");
    }
    @Test(priority = 3) //priority can also be in negative
    public void test_t3(){
        System.out.println("TestCase 3");
    }
    @Test(priority = 1)//default priority is 0
    public void test_t4(){
        System.out.println("TestCase 4");
    }
}
