package com.revworkforce.model;

import java.time.LocalDateTime;

public class Announcement {

    private int announcementId;
    private String title;
    private String message;
    private LocalDateTime createdAt;

    public int getAnnouncementId() {
        return announcementId;
    }
    public void setAnnouncementId(int announcementId) {
        this.announcementId = announcementId;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
