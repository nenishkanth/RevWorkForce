package com.revworkforce.service;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.revworkforce.dao.AnnouncementDAO;
import com.revworkforce.model.Announcement;

public class AnnouncementService {

    private static final Logger logger =
            LogManager.getLogger(AnnouncementService.class);

    private final AnnouncementDAO announcementDAO = new AnnouncementDAO();

    // ================= ADMIN – POST ANNOUNCEMENT =================
    public boolean postAnnouncement(String title,
            String message,
            String createdBy) {

boolean posted =
announcementDAO.insertAnnouncement(title, message, createdBy);

if (posted) {
logger.info("ANNOUNCEMENT POSTED | by={}", createdBy);
} else {
logger.warn("ANNOUNCEMENT FAILED | by={}", createdBy);
}

return posted;
}

    // ================= EMPLOYEE / MANAGER – VIEW =================
    public List<Announcement> getAllAnnouncements() {
        return announcementDAO.getAllAnnouncements();
    }
}
