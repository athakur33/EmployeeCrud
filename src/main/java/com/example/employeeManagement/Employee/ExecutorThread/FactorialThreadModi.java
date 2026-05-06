package com.example.employeeManagement.Employee.ExecutorThread;

public class FactorialThreadModi {

    public static void main(String[] args) {

        long startTime = System.currentTimeMillis();
        //creating pool of threads by array of threads
        Thread[] threads = new Thread[9];
        for(int i =1;i<10;i++){
            int cal = i; //since we need to keep value in lambda as effective final
            //assigning task to thread
            threads[i-1] = new Thread(()-> {
                try {
                    Factorial.calculateFact(cal);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
            //start the thread
            threads[i-1].start();

        }

        //we need to join each thread so the main thread has to wait
        // Move join loop outside - wait for all threads to complete
        for(Thread thread : threads){
            try {
                thread.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
        System.out.println("Total time: "+(System.currentTimeMillis()-startTime));

    }
}
