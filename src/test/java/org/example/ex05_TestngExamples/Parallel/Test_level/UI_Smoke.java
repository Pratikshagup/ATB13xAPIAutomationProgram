package org.example.ex05_TestngExamples.Parallel.Test_level;

import org.testng.annotations.Test;

public class UI_Smoke {
    @Test
    public void test1(){
        System.out.println("UI_Smoke");
        System.out.println(Thread.currentThread().getId());
    }

}
