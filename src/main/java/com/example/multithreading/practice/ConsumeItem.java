package com.example.multithreading.practice;

public class ConsumeItem implements Runnable{

    SharedResource sharedResource;
    public ConsumeItem(SharedResource resource){
        this.sharedResource=resource;
    }
    @Override
    public void run() {
        System.out.println("Consumer thread  "+Thread.currentThread().getName());
        sharedResource.consumeItem();
    }
}
