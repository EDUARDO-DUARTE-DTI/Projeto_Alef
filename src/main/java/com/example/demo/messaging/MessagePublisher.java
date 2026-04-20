package com.example.demo.messaging;

public interface MessagePublisher<T> {
    void publish(T payload);
}