package org.example.MessageBroker;

import java.util.concurrent.BlockingDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;

public class Broker {
    private final BlockingQueue<String> blockingQueue;

    public Broker(){
        this.blockingQueue = new LinkedBlockingQueue<>(3);
    }

    public void producer(String message){
        System.out.println("message producing");
        try {
            blockingQueue.put(message);
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void consumer(){
        try {
            while (true) {
                String message = blockingQueue.take();
                System.out.println("message consumed: " + message);
            }
//            Thread.sleep(2000);
        }catch (InterruptedException ex){
            System.out.println(ex.getMessage());
        }
    }
}
