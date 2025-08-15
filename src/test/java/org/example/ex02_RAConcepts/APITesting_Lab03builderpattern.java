package org.example.ex02_RAConcepts;

public class APITesting_Lab03builderpattern {
    public APITesting_Lab03builderpattern step1(){
        System.out.println("Step1");
        return this;
    }
    public APITesting_Lab03builderpattern step2(){
        System.out.println("Step2");
        return this;
    }
    public APITesting_Lab03builderpattern step3(String para){
        System.out.println("Step3");
        return this;
    }

    public static void main(String[] args) {
        APITesting_Lab03builderpattern bp = new APITesting_Lab03builderpattern();
        bp.step1().step2().step3("Pratiksha");
    }
}
