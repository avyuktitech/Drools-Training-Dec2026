package com.demo;
 
import java.util.ArrayList;
import java.util.List;
 
// Stand-in for an e-mail / SMS service. In a real app this calls an API.
public class ConsoleNotificationService implements NotificationService {
    private final List<String> sent = new ArrayList<>();
 
    @Override public void send(String to, String message) {
        sent.add(to);
        System.out.println("      [SMS to " + to + "] " + message);
    }
    @Override public int sentCount() { return sent.size(); }
}
