package com.fraud.model;

import java.time.LocalDate;

public class AppReview {
    private String appId;
    private String reviewText;
    private int rating;
    private LocalDate date;
    private String userId;

    public AppReview(String appId, String reviewText, int rating, LocalDate date, String userId) {
        this.appId = appId;
        this.reviewText = reviewText;
        this.rating = rating;
        this.date = date;
        this.userId = userId;
    }

    // Getters
    public String getAppId() { return appId; }
    public String getReviewText() { return reviewText; }
    public int getRating() { return rating; }
    public LocalDate getDate() { return date; }
    public String getUserId() { return userId; }

    @Override
    public String toString() {
        return "Review{app='" + appId + "', rating=" + rating + ", date=" + date + "}";
    }
}