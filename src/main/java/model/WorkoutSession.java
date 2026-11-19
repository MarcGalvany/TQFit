package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Sessió d'entrenament d'un dia: conté els exercicis que s'han de fer
 * i la durada màxima disponible (en minuts).
 */
public class WorkoutSession {

    private int maxDuration;
    private List<Exercise> exercises;

    public WorkoutSession(int maxDuration) {
        this.maxDuration = maxDuration;
        this.exercises = new ArrayList<>();
    }

    // Afegeix un exercici a la sessió. hauriaDePermetreAfegirUnExercici()
    public void addExercise(Exercise exercise) {
        exercises.add(exercise);
    }

    // Retorna els exercicis de la sessió.
    public List<Exercise> getExercises() {
        return exercises;
    }
}