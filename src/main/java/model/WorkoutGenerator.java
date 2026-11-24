package model;

public class WorkoutGenerator {

    private ExerciseCatalog catalog;

    public WorkoutGenerator(ExerciseCatalog catalog) {
        this.catalog = catalog;
    }

    /**
     * Genera una rutina d'entrenament a partir del perfil de l'usuari.
     *
     * @param profile perfil de l'usuari
     * @return rutina d'entrenament generada
     */
    public WorkoutPlan generateWorkout(UserProfile profile) {
        WorkoutPlan plan = new WorkoutPlan();

        plan.addSession(DayOfWeek.MONDAY, new WorkoutSession(profile.getSessionDuration()));

        return plan;
    }
}