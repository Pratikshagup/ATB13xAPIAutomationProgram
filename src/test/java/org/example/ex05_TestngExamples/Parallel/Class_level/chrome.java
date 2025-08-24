package org.example.ex05_TestngExamples.Parallel.Class_level;

import org.testng.annotations.Test;

public class chrome {
    @Test
    public void test1(){
        System.out.println("Chrome test");
        System.out.println(Thread.currentThread().getId());
    }
}
// Class level parallelism is used to test cross-browser