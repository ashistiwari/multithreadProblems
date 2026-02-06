package com.example.multithreading.practice;

public class MonitorLockExample {
    public synchronized void task1() {
        try {
            System.out.println("Inside task1");
            Thread.sleep(10000);
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void task2(){
        System.out.println("task2 but before synchronized");
        synchronized (this){
            System.out.println("task inside synchronized");
        }
    }
    public void task3(){
        System.out.println("task3");
    }
}
