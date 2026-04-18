package com.cartman.queue;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class MessageBroker {
    private final Map<String, Producer> producers = new ConcurrentHashMap<>();

    public void initialize() {
        producers.put("/producer1", new Producer(1, "/producer1", Map.of("queue1",
            new Consumer(1, "/consumer1", 8081, "queue1")
        )));
    }

    public Map<String, QueueStatus> getAllQueueStatusByUri(String producerUri) {
        Producer producer = producers.get(producerUri);

        return producer.getConsumers().values().stream()
            .collect(Collectors.toMap(
                c -> c.getQueue(),
                c -> new QueueStatus(c.getQueueStatus(), String.valueOf(c.depth().get()))
            ));
    }

    void route(String producerUri, String message) {
        Producer producer = producers.get(producerUri);

        if (producer == null) {
            throw new IllegalArgumentException("Producer not found for URI: " + producerUri);
        }

        producer.receive(message);
    }
}
