package com.governmentschool.lms.communication;

public interface NotificationService {

    void send(String recipientId, String channel, String message);
}

