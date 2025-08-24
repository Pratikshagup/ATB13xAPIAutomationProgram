package org.example.ex05_TestngExamples.Parallel.Class_level;

import org.testng.annotations.Test;

public class Firefox {
    @Test
    public void test2(){
        System.out.println("Firefox test");
        System.out.println(Thread.currentThread().getId());
    }
}
