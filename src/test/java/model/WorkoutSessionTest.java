package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class WorkoutSessionTest {

    // Partició vàlida: afegir un exercici a una sessió buida amb temps suficient.
    // Comprova que la sessió conté exactament aquest exercici.
    @Test
    void hauriaDePermetreAfegirUnExercici() {
        WorkoutSession session = new WorkoutSession(60);
        Exercise exercise = new Exercise("Sentadilla", "Cames", 3, 12);

        session.addExercise(exercise);

        assertEquals(1, session.getExercises().size());
        assertTrue(session.getExercises().contains(exercise));
    }
    
    // Partició invàlida: afegir un exercici null a la sessió.
    @Test
    void hauriaDeRebutjarExerciciNull() {
        WorkoutSession session = new WorkoutSession(60);

        assertThrows(IllegalArgumentException.class,
                () -> session.addExercise(null));
    }
    
    // Partició invàlida: afegir un exercici amb un nom que ja és a la sessió.
    // Regla: no hi pot haver exercicis duplicats dins d'una mateixa sessió.
    @Test
    void hauriaDeRebutjarExerciciDuplicat() {
        WorkoutSession session = new WorkoutSession(60);
        session.addExercise(new Exercise("Sentadilla", "Cames", 3, 12));

        assertThrows(IllegalArgumentException.class,
                () -> session.addExercise(new Exercise("Sentadilla", "Cames", 4, 10)));
    }
}