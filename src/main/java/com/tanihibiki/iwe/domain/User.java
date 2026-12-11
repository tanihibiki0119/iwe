package com.tanihibiki.iwe.domain;
import java.time.LocalDateTime;

public class User {
    private final Long userId;
    private final String userName;
    private final LocalDateTime createdAt;
    private final LocalDateTime deletedAt;

    public User(Long userId, String userName, LocalDateTime createdAt, LocalDateTime deletedAt) {
        this.userId = userId;
        this.userName = userName;
        this.createdAt = createdAt;
        this.deletedAt = deletedAt;
    }

    public String getUserName() {
        return userName;
    }

    public Long getUserId() {
        return userId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }
}
