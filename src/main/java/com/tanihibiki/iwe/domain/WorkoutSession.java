package com.tanihibiki.iwe.domain;
import java.time.LocalDate;

public class WorkoutSession {
    private final Long sessionId;
    private final Long menuId;
    private final Long userId;
    private final LocalDate sessionDay;

    public WorkoutSession(Long sessionId, Long menuId, Long userId, LocalDate sessionDay) {
        this.sessionId = sessionId;
        this.menuId = menuId;
        this.userId = userId;
        this.sessionDay = sessionDay;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public Long getMenuId() {
        return menuId;
    }

    public Long getUserId() {
        return userId;
    }

    public LocalDate getSessionDay() {
        return sessionDay;
    }
}
