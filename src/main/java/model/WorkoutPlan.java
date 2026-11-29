package model;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class WorkoutPlan {

    private Map<DayOfWeek, WorkoutSession> sessions;

    public WorkoutPlan() {
    	this.sessions = new EnumMap<>(DayOfWeek.class);
    }

    /**
     * Afegeix una sessió d'entrenament a un dia concret de la setmana.
     *
     * @param day dia de la setmana
     * @param session sessió d'entrenament
     */
    public void addSession(DayOfWeek day, WorkoutSession session) {
        if (day == null) {
            throw new IllegalArgumentException(
                    "El dia de la setmana no pot ser nul");
        }

        if (session == null) {
            throw new IllegalArgumentException(
                    "La sessió no pot ser nul·la");
        }

        if (sessions.containsKey(day)) {
            throw new IllegalArgumentException(
                    "Ja existeix una sessió per a aquest dia");
        }

        sessions.put(day, session);
    }

    /**
     * Retorna les sessions de la rutina.
     *
     * @return llista de sessions
     */
    public List<WorkoutSession> getSessions() {
        return List.copyOf(sessions.values());
    }
    
    // Indica si algun exercici amb aquest nom és a alguna sessió del pla.
    // Bucle aniuat: extern = sessions del pla, intern = exercicis de cada sessió.
    // plaBuitNoConteCapExercici(), hauriaDeTrobarExerciciEnUnaSessio()
    public boolean containsExercise(String name) {
        for (WorkoutSession session : sessions.values()) {
            for (Exercise exercise : session.getExercises()) {
                if (exercise.getName().equals(name)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    
}