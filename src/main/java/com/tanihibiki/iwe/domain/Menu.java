package com.tanihibiki.iwe.domain;

public class Menu {
    private final Long userId;
    private final Long menuId;
    private final String menuName;

    public Menu(Long userId, Long menuId, String menuName) {
        this.userId = userId;
        this.menuId = menuId;
        this.menuName = menuName;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getMenuId() {
        return menuId;
    }

    public String getMenuName() {
        return menuName;
    }
}
