package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ExerciseTest {

    @Test
    void shouldCreateExerciseWithValidData() {
        Exercise exercise = new Exercise("Sentadilla", "Cames", 3, 12);

        assertEquals("Sentadilla", exercise.getName());
        assertEquals("Cames", exercise.getMuscleGroup());
        assertEquals(3, exercise.getSets());
        assertEquals(12, exercise.getRepetitions());
    }
}

