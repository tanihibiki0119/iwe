package com.tanihibiki.iwe.domain;

public class WorkoutSet {
    private final Long setId;
    private final Long sessionId;
    private final Long exerciseId;
    private final Double weight;
    private final Integer reps;
    private final int setNumber;
    private final Integer seconds;

    public WorkoutSet(Long setId, Long sessionId, Long exerciseId, Double weight, Integer reps, int setNumber, Integer seconds) {

        if ((weight != null && weight<0) || (reps!=null && reps<0) || (seconds!=null && seconds<0)){
            throw new IllegalArgumentException("負の値は無効です");
        }

        if (setNumber < 1){
            throw new IllegalArgumentException("セット番号は1以上にしてください");
        }

        if (reps==null && seconds==null){
            throw new IllegalArgumentException("反復回数・秒数のいずれかの設定が必要です");
        }

        this.setId = setId;
        this.sessionId = sessionId;
        this.exerciseId = exerciseId;
        this.weight = weight;
        this.reps = reps;
        this.setNumber = setNumber;
        this.seconds = seconds;
    }

    public Long getSetId() {
        return setId;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public Long getExerciseId() {
        return exerciseId;
    }

    public Double getWeight() {
        return weight;
    }

    public Integer getReps() {
        return reps;
    }

    public int getSetNumber() {
        return setNumber;
    }

    public Integer getSeconds() {
        return seconds;
    }
}
