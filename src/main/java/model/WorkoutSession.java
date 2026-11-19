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

    // Afegeix un exercici a la sessió.
    // Precondició: l'exercici no pot ser null. hauriaDeRebutjarExerciciNull()
    // Precondició: no pot haver-hi cap exercici amb el mateix nom. hauriaDeRebutjarExerciciDuplicat()
    public void addExercise(Exercise exercise) {
    	if (exercise == null) {
            throw new IllegalArgumentException("L'exercici no pot ser nul");
        }
        
    	for (Exercise existing : exercises) {
            if (existing.getName().equals(exercise.getName())) {
                throw new IllegalArgumentException(
                        "L'exercici " + exercise.getName() + " ja és a la sessió");
            }
        }
        exercises.add(exercise);
    }

    // Retorna els exercicis de la sessió.
    public List<Exercise> getExercises() {
        return exercises;
    }
}