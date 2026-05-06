package com.example.employeeManagement.Employee.ExecutorThread;

import static com.example.employeeManagement.Employee.ExecutorThread.Factorial.calculateFact;

public class FactorialThread {

    public static void main(String[] args) throws InterruptedException {
        long startTime = System.currentTimeMillis();
        for(int i = 1;i<=10;i++){
            int cal = i;
            Thread t = new Thread(() -> {
                try {
                    Factorial.calculateFact(cal);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
            t.start();
            t.join();
        }

        System.out.println("Total time: "+(System.currentTimeMillis()-startTime));
    }
}
