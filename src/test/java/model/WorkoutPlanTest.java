package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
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
    
    /**
     * Comprova que es pot afegir una sessió a un dia concret
     * de la setmana i que queda correctament emmagatzemada.
     */
    @Test
    void hauriaDeAfegirSessioAUnDia() {
        WorkoutPlan plan = new WorkoutPlan();
        WorkoutSession session = new WorkoutSession(60);

        plan.addSession(DayOfWeek.MONDAY, session);

        assertEquals(1, plan.getSessions().size());
        assertSame(session, plan.getSessions().get(0));
    }
    
    /**
     * Comprova que no es poden afegir dues sessions d'entrenament
     * al mateix dia de la setmana.
     */
    @Test
    void hauriaDeRebutjarDuesSessionsElMateixDia() {
        WorkoutPlan plan = new WorkoutPlan();
        WorkoutSession primera = new WorkoutSession(60);
        WorkoutSession segona = new WorkoutSession(45);

        plan.addSession(DayOfWeek.MONDAY, primera);

        assertThrows(IllegalArgumentException.class,
                () -> plan.addSession(DayOfWeek.MONDAY, segona));
    }
    
    /**
     * Comprova que no es pot afegir una sessió nul·la
     * a un dia de la setmana.
     */ 
    @Test
    void hauriaDeRebutjarSessioNull() {
        WorkoutPlan plan = new WorkoutPlan();

        assertThrows(IllegalArgumentException.class,
                () -> plan.addSession(DayOfWeek.MONDAY, null));
    }
    
    /**
     * Comprova que no es pot assignar una sessió a un dia nul.
     */
    @Test
    void hauriaDeRebutjarDiaNull() {
        WorkoutPlan plan = new WorkoutPlan();
        WorkoutSession session = new WorkoutSession(60);

        assertThrows(IllegalArgumentException.class,
                () -> plan.addSession(null, session));
    }
    
    /**
     * Comprova que la rutina conserva totes les sessions
     * afegides en diferents dies de la setmana.
     */
    @Test
    void hauriaDeRetornarTotesLesSessions() {
        WorkoutPlan plan = new WorkoutPlan();
        WorkoutSession dilluns = new WorkoutSession(60);
        WorkoutSession dimecres = new WorkoutSession(45);
        WorkoutSession divendres = new WorkoutSession(90);

        plan.addSession(DayOfWeek.MONDAY, dilluns);
        plan.addSession(DayOfWeek.WEDNESDAY, dimecres);
        plan.addSession(DayOfWeek.FRIDAY, divendres);

        assertEquals(3, plan.getSessions().size());
        assertTrue(plan.getSessions().contains(dilluns));
        assertTrue(plan.getSessions().contains(dimecres));
        assertTrue(plan.getSessions().contains(divendres));
    }
    
    // Mock object (Mockito) de WorkoutSession: el pla només ha de guardar la sessió,
    // sense cridar cap dels seus mètodes (verifyNoInteractions).
    @Test
    void hauriaDeGuardarSessioMockSenseInteractuarHi() {
        WorkoutPlan plan = new WorkoutPlan();
        WorkoutSession session = mock(WorkoutSession.class);

        plan.addSession(DayOfWeek.TUESDAY, session);

        assertSame(session, plan.getSessions().get(0));
        verifyNoInteractions(session);
    }
    
    // Loop testing (bucle aniuat de containsExercise): 0 iteracions del bucle extern.
    // Un pla sense sessions no conté cap exercici.
    @Test
    void plaBuitNoConteCapExercici() {
        WorkoutPlan plan = new WorkoutPlan();

        assertFalse(plan.containsExercise("Flexions"));
    }
    
    // Loop testing (bucle aniuat de containsExercise): 1 iteració del bucle extern
    // i 1 del bucle intern. La sessió conté l'exercici → true.
    @Test
    void hauriaDeTrobarExerciciEnUnaSessio() {
        WorkoutPlan plan = new WorkoutPlan();
        WorkoutSession session = new WorkoutSession(60);
        session.addExercise(new Exercise("Flexions", "Pit", 3, 12));
        plan.addSession(DayOfWeek.MONDAY, session);

        assertTrue(plan.containsExercise("Flexions"));
    }
    
    
}
