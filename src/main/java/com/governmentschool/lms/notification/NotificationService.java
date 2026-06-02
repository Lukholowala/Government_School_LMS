package com.governmentschool.lms.notification;

public interface NotificationService {

    void send(String recipientId, String message);
}

