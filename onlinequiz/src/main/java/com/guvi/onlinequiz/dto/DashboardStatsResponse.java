package com.guvi.onlinequiz.dto;

public class DashboardStatsResponse {

    private long totalQuizzes;
    private long totalQuestions;
    private long totalUsers;
    private long totalAttempts;

    public DashboardStatsResponse(
            long totalQuizzes,
            long totalQuestions,
            long totalUsers,
            long totalAttempts) {

        this.totalQuizzes = totalQuizzes;
        this.totalQuestions = totalQuestions;
        this.totalUsers = totalUsers;
        this.totalAttempts = totalAttempts;
    }

    public long getTotalQuizzes() {
        return totalQuizzes;
    }

    public long getTotalQuestions() {
        return totalQuestions;
    }

    public long getTotalUsers() {
        return totalUsers;
    }

    public long getTotalAttempts() {
        return totalAttempts;
    }
}