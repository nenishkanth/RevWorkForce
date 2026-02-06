package com.revworkforce.model;

public class Goal {

    private int goalId;
    private int reviewId;
    private String goalDescription;
    private String deadline;
    private String priority;
    private String status;
    private String successMetrics;

    public int getGoalId() {
        return goalId;
    }
    public void setGoalId(int goalId) {
        this.goalId = goalId;
    }

    public int getReviewId() {
        return reviewId;
    }
    public void setReviewId(int reviewId) {
        this.reviewId = reviewId;
    }

    public String getGoalDescription() {
        return goalDescription;
    }
    public void setGoalDescription(String goalDescription) {
        this.goalDescription = goalDescription;
    }

    public String getDeadline() {
        return deadline;
    }
    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    public String getPriority() {
        return priority;
    }
    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
	public String getSuccessMetrics() {
		return successMetrics;
	}
	public void setSuccessMetrics(String successMetrics) {
		this.successMetrics = successMetrics;
	}
}
