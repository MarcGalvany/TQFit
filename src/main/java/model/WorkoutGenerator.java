package model;

public class WorkoutGenerator {

    private ExerciseCatalog catalog;

    public WorkoutGenerator(ExerciseCatalog catalog) {
        this.catalog = catalog;
    }
    
    /**
     * Comprova si el material de l'usuari és compatible amb el requerit
     * per l'exercici.
     */
    private boolean isEquipmentCompatible(Equipment userEquipment, Equipment exerciseEquipment) {
        if (userEquipment == Equipment.GYM) {
            return true;
        }
        if (userEquipment == Equipment.HOME) {
            return exerciseEquipment != Equipment.GYM;
        }
        return exerciseEquipment == Equipment.NO_EQUIPMENT;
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
            if (exercise.getLevel().ordinal() <= profile.getLevel().ordinal() && isEquipmentCompatible(profile.getEquipment(), exercise.getEquipment())) {
                session.addExercise(exercise);
            }
        }

        plan.addSession(DayOfWeek.MONDAY, session);

        return plan;
    }
}