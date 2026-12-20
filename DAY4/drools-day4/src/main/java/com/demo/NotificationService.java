package com.demo;
 
public interface NotificationService {
    void send(String to, String message);
    int sentCount();
}
