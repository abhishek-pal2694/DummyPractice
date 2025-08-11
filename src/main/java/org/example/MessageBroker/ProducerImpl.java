package org.example.MessageBroker;

public class ProducerImpl implements Producer{

    private Broker messageBroker;

    ProducerImpl(Broker broker){
        this.messageBroker = broker;
    }
    public void produce(String message){
        messageBroker.producer(message);
    }
}
