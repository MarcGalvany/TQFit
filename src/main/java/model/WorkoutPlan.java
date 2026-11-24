package model;

import java.util.ArrayList;
import java.util.List;

public class WorkoutPlan {

    private List<WorkoutSession> sessions;

    public WorkoutPlan() {
        this.sessions = new ArrayList<>();
    }

    public List<WorkoutSession> getSessions() {
        return List.copyOf(sessions);
    }
}