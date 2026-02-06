package com.revworkforce.model;

public class PerformanceReview {

    private int reviewId;
    private String employeeId;
    private int reviewYear;

    private String selfAssessment;
    private String achievements;
    private String areasOfImprovement;
    private int selfRating;

    private Integer managerRating;
    private String managerFeedback;

    private String status;
    private String reviewedBy;

    public int getReviewId() {
        return reviewId;
    }
    public void setReviewId(int reviewId) {
        this.reviewId = reviewId;
    }

    public String getEmployeeId() {
        return employeeId;
    }
    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public int getReviewYear() {
        return reviewYear;
    }
    public void setReviewYear(int reviewYear) {
        this.reviewYear = reviewYear;
    }

    public String getSelfAssessment() {
        return selfAssessment;
    }
    public void setSelfAssessment(String selfAssessment) {
        this.selfAssessment = selfAssessment;
    }

    public String getAchievements() {
        return achievements;
    }
    public void setAchievements(String achievements) {
        this.achievements = achievements;
    }

    public String getAreasOfImprovement() {
        return areasOfImprovement;
    }
    public void setAreasOfImprovement(String areasOfImprovement) {
        this.areasOfImprovement = areasOfImprovement;
    }

    public int getSelfRating() {
        return selfRating;
    }
    public void setSelfRating(int selfRating) {
        this.selfRating = selfRating;
    }

    public Integer getManagerRating() {
        return managerRating;
    }
    public void setManagerRating(Integer managerRating) {
        this.managerRating = managerRating;
    }

    public String getManagerFeedback() {
        return managerFeedback;
    }
    public void setManagerFeedback(String managerFeedback) {
        this.managerFeedback = managerFeedback;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
	public String getReviewedBy() {
		return reviewedBy;
	}
	public void setReviewedBy(String reviewedBy) {
		this.reviewedBy = reviewedBy;
	}
}
