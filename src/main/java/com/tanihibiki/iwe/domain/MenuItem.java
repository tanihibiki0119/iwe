package com.tanihibiki.iwe.domain;

public class MenuItem {
    private final Long menuId;
    private final Long menuItemId;
    private final Long exerciseId;
    private final Integer targetReps;
    private final Double targetWeight;
    private final int targetSets;
    private final Integer targetRir;
    private final Integer targetSeconds;

    public MenuItem(Long menuId, Long menuItemId, Long exerciseId, Integer targetReps, Double targetWeight, int targetSets, Integer targetRir, Integer targetSeconds){

        if (targetReps==null && targetRir==null && targetSeconds==null){
            throw new IllegalArgumentException("回数・RIR・秒数のいずれかの設定が必要です");
        }

        this.menuId = menuId;
        this.menuItemId = menuItemId;
        this.exerciseId = exerciseId;
        this.targetReps = targetReps;
        this.targetWeight = targetWeight;
        this.targetSets = targetSets;
        this.targetRir = targetRir;
        this.targetSeconds = targetSeconds;
    }

    public Long getMenuId() {
        return menuId;
    }

    public Integer getTargetReps() {
        return targetReps;
    }

    public Double getTargetWeight() {
        return targetWeight;
    }

    public int getTargetSets() {
        return targetSets;
    }

    public Integer getTargetRir() {
        return targetRir;
    }

    public Integer getTargetSeconds() {
        return targetSeconds;
    }

    public Long getMenuItemId() {
        return menuItemId;
    }

    public Long getExerciseId() {
        return exerciseId;
    }
}