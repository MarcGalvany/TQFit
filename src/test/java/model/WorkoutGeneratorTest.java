package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class WorkoutGeneratorTest {

    /**
     * Comprova que es pot generar una rutina a partir
     * d'un perfil d'usuari i un catàleg d'exercicis.
     */
    @Test
    void hauriaDeGenerarRutinaAmbPerfilValid() {
        ExerciseCatalog catalog = new ExerciseCatalog();
        catalog.addExercise(new Exercise("Flexions", "Pit", 3, 12, Level.BEGINNER, Equipment.NO_EQUIPMENT));

        UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 1, 60, Equipment.NO_EQUIPMENT);

        WorkoutGenerator generator = new WorkoutGenerator(catalog);

        WorkoutPlan plan = generator.generateWorkout(profile);

        assertNotNull(plan);
        assertEquals(1, plan.getSessions().size());
    }
    
    /**
     * Comprova que la rutina generada conté exercicis
     * disponibles al catàleg i compatibles amb el perfil.
     */
    @Test
    void hauriaDeIncloureExercicisDelCataleg() {
        ExerciseCatalog catalog = new ExerciseCatalog();

        Exercise flexions = new Exercise("Flexions", "Pit", 3, 12, Level.BEGINNER, Equipment.NO_EQUIPMENT);

        catalog.addExercise(flexions);

        UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 1, 60, Equipment.NO_EQUIPMENT);

        WorkoutGenerator generator = new WorkoutGenerator(catalog);

        WorkoutPlan plan = generator.generateWorkout(profile);

        assertTrue(plan.getSessions().get(0).getExercises().contains(flexions));
    }
}
