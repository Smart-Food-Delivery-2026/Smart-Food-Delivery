package org.example.service;

import java.util.ArrayList;
import java.util.List;

public class MockNotificationService implements NotificationService {

    private List<String> sentMessages;

    public MockNotificationService() {
        this.sentMessages = new ArrayList<>();
    }

    @Override
    public void sendNotification(String recipient, String message) {
        String log = recipient + ": " + message;
        sentMessages.add(log);
    }

    public List<String> getSentMessages() {
        return sentMessages;
    }

    public boolean wasMessageSent(String substring) {
        for (String msg : sentMessages) {
            if (msg.contains(substring)) {
                return true;
            }
        }
        return false;
    }
}