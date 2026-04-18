package com.cartman.queue;

import java.util.concurrent.atomic.AtomicLong;

import com.cartman.util.Constants;

public class Consumer {
    private final int id;
    private final String uri;
    private final int port;
    private final String queue;
    private final String queueStatus;
    private final AtomicLong depth;

    public Consumer(int id, String uri, int port, String queue) {
        this.id = id;
        this.uri = uri;
        this.port = port;
        this.queue = queue;
        this.depth = new AtomicLong(0);
        this.queueStatus = Constants.RUNNING;
    }

    public int getId() {
        return id;
    }

    public String getUri() {
        return uri;
    }

    public int getPort() {
        return port;
    }

    public String getQueue() {
        return queue;
    }

    public String getQueueStatus() {
        return queueStatus;
    }

    public AtomicLong depth() {
        return depth;
    }

    public void receive(String message) {
        depth.incrementAndGet();

    }
}