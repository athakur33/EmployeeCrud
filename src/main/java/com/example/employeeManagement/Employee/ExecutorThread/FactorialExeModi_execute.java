package com.example.employeeManagement.Employee.ExecutorThread;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class FactorialExeModi_execute {

    public static void main(String[] args) throws InterruptedException {

        long startTime = System.currentTimeMillis();
        Executor executor = Executors.newFixedThreadPool(3);
        // int cal;
        for(int i=1;i<10;i++){
            int cal = i;
            executor.execute(()-> {
                try {
                    Factorial.calculateFact(cal);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
        }

        //System.exit(0);
     //   executor.shutdown(); not req as Executor only has one abstract method execute

        //this will act like join tht main thread will wait for 10 secs if within tht time the task is finished or not
      //  executor.awaitTermination(10000, TimeUnit.MILLISECONDS);
       // System.out.println("Total Time: "+(System.currentTimeMillis() - startTime));

    }

    }


