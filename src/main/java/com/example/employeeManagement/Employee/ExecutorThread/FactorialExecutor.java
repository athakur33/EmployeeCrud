package com.example.employeeManagement.Employee.ExecutorThread;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FactorialExecutor {

    public static void main(String[] args) {
        //create threadpool
        ExecutorService executor = Executors.newFixedThreadPool(3);
        for(int i =1;i<10;i++){
            int cal = i;
            //provided the task which threads need to perform
            executor.submit(() -> {
                try {
                    Factorial.calculateFact(cal);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });

        }

       // executor.submit(()-> System.out.println("Again trying to submit task"));
        //we need to shut the executor as we can reuse the threads from pool again if req
        executor.shutdown(); //it will no more accept any task
        //will wait for previously submitted task to complete then it will shutdown

       // executor.submit(()-> System.out.println("Again trying to submit task"));


    }
}
