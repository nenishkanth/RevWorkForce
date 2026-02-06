package com.revworkforce.model;

public class LeaveType {

    private int leaveTypeId;
    private String leaveName;
    private String description;
    private int maxPerYear;
    private boolean isActive;

    // ===== GETTERS & SETTERS =====

    public int getLeaveTypeId() {
        return leaveTypeId;
    }

    public void setLeaveTypeId(int leaveTypeId) {
        this.leaveTypeId = leaveTypeId;
    }

    public String getLeaveName() {
        return leaveName;
    }

    public void setLeaveName(String leaveName) {
        this.leaveName = leaveName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getMaxPerYear() {
        return maxPerYear;
    }

    public void setMaxPerYear(int maxPerYear) {
        this.maxPerYear = maxPerYear;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }
}
