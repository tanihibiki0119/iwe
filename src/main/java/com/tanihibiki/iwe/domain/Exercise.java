package com.tanihibiki.iwe.domain;

public class Exercise {
    private final Long exerciseId;
    private final String exerciseName;
    private final String bodyPart;

    public Exercise(Long exerciseId, String exerciseName, String bodyPart){
        this.exerciseName = exerciseName;
        this.exerciseId = exerciseId;
        this.bodyPart = bodyPart;
    }

    public String getExerciseName(){
        return exerciseName;
    }

    public String getBodyPart(){
        return bodyPart;
    }

    public Long getExerciseId(){
        return exerciseId;
    }
}
