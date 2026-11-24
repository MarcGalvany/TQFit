package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class WorkoutPlanTest {

    /**
     * Comprova que es pot crear una rutina sense sessions
     * i que inicialment no conté cap entrenament.
     */
    @Test
    void hauriaDeCrearRutinaBuida() {
        WorkoutPlan plan = new WorkoutPlan();

        assertNotNull(plan);
        assertTrue(plan.getSessions().isEmpty());
    }
}
