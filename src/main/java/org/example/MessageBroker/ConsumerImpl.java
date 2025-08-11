package org.example.MessageBroker;

public class ConsumerImpl implements Consumer{

    private Broker messageBroker;

    ConsumerImpl(Broker broker){
        messageBroker = broker;
    }
    public void consume(){
        System.out.println("Message consumed");
        messageBroker.consumer();
    }
}
