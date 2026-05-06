package com.example.employeeManagement.Employee.ExecutorThread;

public class Factorial {

    public static void main(String[] args) throws InterruptedException {
        long startTime = System.currentTimeMillis();
        for(int i = 1;i<=10;i++){
            calculateFact(i);
        }
        System.out.println("Total time: "+(System.currentTimeMillis()-startTime));
    }

    public static void calculateFact(int i) throws InterruptedException {

        Thread.sleep(1000);
        int result =1;
        for(int k=1;k<=i;k++){
            result*=k;
        }
        System.out.println(result);
    }
}
