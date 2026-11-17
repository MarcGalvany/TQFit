package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ExerciseTest {

    @Test
    void hauriaDeCrearExerciciAmbDadesValides() {
        Exercise exercise = new Exercise("Sentadilla", "Cames", 3, 12);

        assertEquals("Sentadilla", exercise.getName());	    // verifica nom correcte
        assertEquals("Cames", exercise.getMuscleGroup());   // verifica grup muscular correcte
        assertEquals(3, exercise.getSets());				// verifica series vàlides	   
        assertEquals(12, exercise.getRepetitions());		// verifica repeticions per sèrie vàlides
    }

    @Test
    void hauriaDeRebutjarNomEnBlanc() {
        assertThrows(IllegalArgumentException.class,
                () -> new Exercise(" ", "Cames", 3, 12));	// rebutjar nom en blanc d'un exercici
    }
    
    @Test
    void hauriaDeRebutjarSeriesZero() {
    	assertThrows(IllegalArgumentException.class,
                () -> new Exercise("Sentadilla", "Cames", 0, 12)); //verifica que series siguin !=0 
    }
    
    @Test
    void hauriadeRebutjarSeriesNegatives() {
    	assertThrows(IllegalArgumentException.class,
                () -> new Exercise("Sentadilla", "Cames", -1, 12)); // rebutjar series negatives
    	
    }
    
    @Test
    void hauriaDeRebutjarRepeticionsNegatives() {
    	assertThrows(IllegalArgumentException.class,
                () -> new Exercise("Sentadilla", "Cames", 3, -1)); // rebutjar repeticions negatives
    }
    
    @Test
    void hauriaDeRebutjarRepeticionsZero() {
    	assertThrows(IllegalArgumentException.class,
                () -> new Exercise("Sentadilla", "Cames", 3, 0)); //verifica que repeticions siguin !=0 
    }
    
    @Test
    void hauriaDeRebutjarGrupMuscularEnBlanc() {
        assertThrows(IllegalArgumentException.class,
                () -> new Exercise("Sentadilla", " ", 3, 12)); //comprovar que muscleGroup no sigui nul ni buit
    }
    
    @Test
    void testCreateExerciseWithLevelAndEquipment() {
        Exercise exercise = new Exercise(
            "Bench Press",
            "Chest",
            3,
            10,
            Level.BEGINNER,
            Equipment.GYM
        );

        assertEquals(Level.BEGINNER, exercise.getLevel());
        assertEquals(Equipment.GYM, exercise.getEquipment());
    }
    
    @Test
    void shouldRejectNullLevel() {
        assertThrows(IllegalArgumentException.class, () ->
            new Exercise(
                "Bench Press",
                "Chest",
                3,
                10,
                null,
                Equipment.GYM
            )
        );
    }

    @Test
    void shouldRejectNullEquipment() {
        assertThrows(IllegalArgumentException.class, () ->
            new Exercise(
                "Bench Press",
                "Chest",
                3,
                10,
                Level.BEGINNER,
                null
            )
        );
    }
}

