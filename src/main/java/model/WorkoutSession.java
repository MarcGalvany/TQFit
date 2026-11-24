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
    // Minuts que compta cada sèrie (inclou el descans).
    private static final int MINUTS_PER_SERIE = 2;

    // Precondició: maxDuration ha d'estar entre 15 i 180 minuts.
    // hauriaDeRebutjarDuradaMaximaForaDeRang()
    public WorkoutSession(int maxDuration) {
        if (maxDuration < 15 || maxDuration > 180) {
            throw new IllegalArgumentException(
                    "La durada màxima ha d'estar entre 15 i 180 minuts");
        }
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
    	// Precondició: la durada total no pot superar maxDuration.
        // hauriaDeRebutjarExerciciQueSuperaDuradaMaxima()
        int novaDurada = getTotalDuration() + exercise.getSets() * MINUTS_PER_SERIE;
        if (novaDurada > maxDuration) {
            throw new IllegalArgumentException(
                    "L'exercici " + exercise.getName() + " supera la durada màxima de la sessió");
        }

        exercises.add(exercise);
    }

    /**
     * Retorna una còpia no modificable de la llista d'exercicis de la sessió.
     *
     * @return llista no modificable d'exercicis
     */
    public List<Exercise> getExercises() {
        return List.copyOf(exercises);
    }
    
    // Retorna la durada total de la sessió en minuts: suma de sèries * MINUTS_PER_SERIE.
    // hauriaDeCalcularDuradaTotal()
    public int getTotalDuration() {
        int total = 0;
        for (Exercise exercise : exercises) {
            total += exercise.getSets() * MINUTS_PER_SERIE;
        }
        return total;
    }
}