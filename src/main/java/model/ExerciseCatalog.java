package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Catàleg que emmagatzema els exercicis disponibles per generar rutines.
 */
public class ExerciseCatalog {

    private List<Exercise> exercises;

    public ExerciseCatalog() {
        this.exercises = new ArrayList<>();
    }

    // Afegeix un exercici al catàleg. hauriaDePermetreAfegirUnExercici()
 // Precondició: l'exercici no pot ser null. hauriaDeRebutjarExerciciNull()
    public void addExercise(Exercise exercise) {
        if(exercise==null) {
        	throw new IllegalArgumentException("L'exercici no pot ser nul");
        }
    	exercises.add(exercise);
    }

    // Retorna els exercicis del catàleg.
    public List<Exercise> getExercises() {
        return exercises;
    }
}