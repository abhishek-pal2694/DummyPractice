package org.example.MessageBroker;

public class Main {

    public static void main(String[] args) {
        Broker broker = new Broker();
        Producer producer = new ProducerImpl(broker);
        producer.produce("Hello");
        Consumer consumer = new ConsumerImpl(broker);
        //consumer.consume();


        new Thread(()-> producer.produce("message from thread 1")).start();
        new Thread(()-> producer.produce("message from thread 2")).start();
        new Thread(consumer::consume).start();
        //new Thread(()-> System.out.println(consumer.consume())).start();

    }
}
