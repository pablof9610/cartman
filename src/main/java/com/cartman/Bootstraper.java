package com.cartman;

import com.cartman.queue.MessageBroker;
import com.cartman.service.http.NettyServer;

public class Bootstraper {
    public static void main(String[] args) {
        int port;
        if (args.length > 0) {
            port = Integer.parseInt(args[0]);
        } else {
            port = 8080;
        }

        try {
            System.out.println("Initializing message broker...");
            final MessageBroker broker = new MessageBroker();
            System.out.println("Initializing Netty server...");
            final NettyServer server = new NettyServer();
            broker.initialize();
            server.run(port, broker);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
