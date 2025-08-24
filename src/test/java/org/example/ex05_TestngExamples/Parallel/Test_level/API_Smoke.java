package org.example.ex05_TestngExamples.Parallel.Test_level;

import org.testng.annotations.Test;

public class API_Smoke {
    @Test
    public void test2(){
        System.out.println("API_Smoke");
        System.out.println(Thread.currentThread().getId());
    }
}
