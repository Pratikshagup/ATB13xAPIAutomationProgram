package org.example.ex02_RAConcepts;

public class APITesting_Lab02NBP {

        public void step1(){
            System.out.println("Step1");
        }
        public void step2(){
            System.out.println("Step2");
        }
        public void step3(String para){
            System.out.println("Step3");
        }

    public static void main(String[] args) {
        APITesting_Lab02NBP nbp = new APITesting_Lab02NBP();
        nbp.step1();
        nbp.step3("Pratiksha");
        nbp.step2();
    }
}
