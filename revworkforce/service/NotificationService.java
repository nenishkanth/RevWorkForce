package com.revworkforce.service;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.revworkforce.dao.NotificationDAO;
import com.revworkforce.model.Notification;

public class NotificationService {

    private static final Logger logger =
            LogManager.getLogger(NotificationService.class);

    private final NotificationDAO notificationDAO =
            new NotificationDAO();

    // EMPLOYEE – VIEW NOTIFICATIONS
    public List<Notification> getMyNotifications(String employeeId) {

        logger.info("VIEW NOTIFICATIONS | employeeId={}", employeeId);

        return notificationDAO.getNotifications(employeeId);
    }

    // EMPLOYEE – MARK AS READ
    public void markAsRead(String employeeId) {

        notificationDAO.markAsRead(employeeId);

        logger.info("NOTIFICATIONS MARKED READ | employeeId={}", employeeId);
    }
}
