package com.example.multithreading.practice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		/*SpringApplication.run(Application.class, args);
		MonitorLockExample obj=new MonitorLockExample();
		Thread t1=new Thread(()->{
			obj.task1();
		});
		Thread t2=new Thread(()->{
			obj.task2();
		});
		Thread t3=new Thread(()-> {
			obj.task3();
		});
		t1.start();
		t2.start();
		t3.start();*/
		System.out.println("Main thread start");

		SharedResource sharedResource=new SharedResource();
		Thread producerThread=new Thread(new ProduceItem(sharedResource));
		/*  alternative way to create thread
		Thread producerthread=new Thread(()->{
			System.out.println("Consumer thread  "+Thread.currentThread().getName());
			sharedResource.consumeItem();
		});
		*/
		Thread consumerThread=new Thread(new ConsumeItem(sharedResource));
		System.out.println("Main method end");
		producerThread.start();
		consumerThread.start();


	}

}
