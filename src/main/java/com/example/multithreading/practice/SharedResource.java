package com.example.multithreading.practice;

public class SharedResource {
    boolean isItemAvailable=false;
    public synchronized void addItem(){
        isItemAvailable=true;
        System.out.println("Item added by  "+Thread.currentThread().getName());
        notifyAll();
    }
    public synchronized void consumeItem(){
        System.out.println("consume method invoked by :" +Thread.currentThread().getName());
        //usinng while loop to avoid spurious wake-up, sometimes by system noise
        while (!isItemAvailable){
            try{
                System.out.println("Thread : "+Thread.currentThread().getName()+"  is waiting now");
                wait();
            }catch (Exception e){
                //exception handling
            }
        }
        System.out.println("Item consumed by "+Thread.currentThread().getName());
        isItemAvailable=false;
    }
}
