package com.cartman.queue;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Producer {
    private final int id;
    private final String uri;
    private final Map<String, Consumer> consumers = new ConcurrentHashMap<>();

    public Producer(int id, String uri, Map<String, Consumer> consumers) {
        this.id = id;
        this.uri = uri;
        this.consumers.putAll(consumers);
    }

    public void initialize() {

    }

    public void receive(String message) {
    }

    public int getId() {
        return id;
    }

    public String getUri() {
        return uri;
    }

    public Map<String, Consumer> getConsumers() {
        return consumers;
    }
}