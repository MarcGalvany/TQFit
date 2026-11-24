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

        WorkoutSession session = new WorkoutSession(profile.getSessionDuration());

        for (Exercise exercise : catalog.getExercises()) {
            if (exercise.getLevel().ordinal() <= profile.getLevel().ordinal()) {
                session.addExercise(exercise);
            }
        }

        plan.addSession(DayOfWeek.MONDAY, session);

        return plan;
    }
}