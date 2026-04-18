package com.cartman.service.http;

import java.nio.charset.StandardCharsets;
import java.util.Map;

import com.cartman.queue.MessageBroker;
import com.cartman.queue.QueueStatus;

import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.DefaultFullHttpResponse;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpVersion;

/*
    Handles a server-side channel.
*/
public class NettyRequestHandler extends SimpleChannelInboundHandler<FullHttpRequest> {

    private final MessageBroker broker;

    public NettyRequestHandler(MessageBroker broker) {
        this.broker = broker;
    }

    @Override
    public void channelRead0(ChannelHandlerContext ctx, FullHttpRequest request) {

        String uri = request.uri();
        HttpMethod method = request.method();

        if (method.equals(HttpMethod.GET)) {
            Map<String, QueueStatus> queues = broker.getAllQueueStatusByUri(uri);

            StringBuilder content = new StringBuilder();
            content.append("URI: ").append(uri).append("\n");
            content.append("This integration has the following queues:\n");

            for (Map.Entry<String, QueueStatus> entry : queues.entrySet()) {
                QueueStatus q = entry.getValue();
                content.append("  - ")
                    .append("{")
                    .append(entry.getKey())
                    .append("} - [")
                    .append(q.status())
                    .append(" / ")
                    .append(q.depth())
                    .append(" msg]\n");
            }

            byte[] bytes = content.toString().getBytes(StandardCharsets.UTF_8);

            FullHttpResponse response = new DefaultFullHttpResponse(
                HttpVersion.HTTP_1_1,
                HttpResponseStatus.OK,
                Unpooled.wrappedBuffer(bytes)
            );

            response.headers().set(HttpHeaderNames.CONTENT_TYPE, "text/plain");
            response.headers().set(HttpHeaderNames.CONTENT_LENGTH, bytes.length);

            ctx.writeAndFlush(response);
        }
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        cause.printStackTrace();
        ctx.close();
    }
}
