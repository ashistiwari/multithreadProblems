package com.example.multithreading.practice;

public class ProduceItem implements Runnable{
    SharedResource sharedResource;

    public ProduceItem(SharedResource resource){
        this.sharedResource=resource;
    }
    @Override
    public void run() {
        System.out.println("Producer Thread "+Thread.currentThread().getName());
        try {
            Thread.sleep(2000);
        }catch (Exception e){
            //
        }
        sharedResource.addItem();
    }
}
