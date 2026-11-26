package view;

import model.WorkoutPlan;

public class WebWorkoutView implements WorkoutView {

    private WorkoutPlan workoutPlan;
    private String errorMessage;

    @Override
    public void showWorkoutPlan(WorkoutPlan plan) {
        this.workoutPlan = plan;
    }

    @Override
    public void showError(String message) {
        this.errorMessage = message;
    }

    public WorkoutPlan getWorkoutPlan() {
        return workoutPlan;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}