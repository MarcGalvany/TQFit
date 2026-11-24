package model;

import java.util.ArrayList;
import java.util.List;

public class WorkoutGenerator {

    private ExerciseCatalog catalog;

    public WorkoutGenerator(ExerciseCatalog catalog) {
        if (catalog == null) {
            throw new IllegalArgumentException("El catàleg no pot ser nul");
        }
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
     * Adapta les sèries i repeticions d'un exercici segons l'objectiu de l'usuari.
     */
    private Exercise adaptExercise(Exercise exercise, Goal goal) {
        int sets;
        int repetitions;

        switch (goal) {
            case STRENGTH:
                sets = 4;
                repetitions = 5;
                break;
            case HYPERTROPHY:
                sets = 3;
                repetitions = 10;
                break;
            case ENDURANCE:
                sets = 3;
                repetitions = 18;
                break;
            case WEIGHT_LOSS:
                sets = 3;
                repetitions = 15;
                break;
            default:
                throw new IllegalArgumentException("Objectiu no vàlid");
        }

        return new Exercise(exercise.getName(), exercise.getMuscleGroup(), sets, repetitions, exercise.getLevel(), exercise.getEquipment());
    }

    /**
     * Genera una rutina d'entrenament a partir del perfil de l'usuari.
     *
     * @param profile perfil de l'usuari
     * @return rutina d'entrenament generada
     */



	public WorkoutPlan generateWorkout(UserProfile profile) {
	    if (profile == null) {
	        throw new IllegalArgumentException("El perfil d'usuari no pot ser nul");
	    }
	
	    WorkoutPlan plan = new WorkoutPlan();
	    DayOfWeek[] days = DayOfWeek.values();
	    List<Exercise> compatibleExercises = new ArrayList<>();
	
	    for (Exercise exercise : catalog.getExercises()) {
	        boolean compatibleLevel = exercise.getLevel().ordinal() <= profile.getLevel().ordinal();
	        boolean compatibleEquipment = isEquipmentCompatible(profile.getEquipment(), exercise.getEquipment());
	
	        if (compatibleLevel && compatibleEquipment) {
	            compatibleExercises.add(exercise);
	        }
	    }
	
	    List<String> muscleGroups = new ArrayList<>();
	
	    for (Exercise exercise : compatibleExercises) {
	        if (!muscleGroups.contains(exercise.getMuscleGroup())) {
	            muscleGroups.add(exercise.getMuscleGroup());
	        }
	    }
	
	    List<String> previousMuscleGroups = new ArrayList<>();
	    boolean hasExercises = false;
	
	    for (int i = 0; i < profile.getTrainingDays(); i++) {
	        WorkoutSession session = new WorkoutSession(profile.getSessionDuration());
	        List<String> currentMuscleGroups = new ArrayList<>();
	
	        for (Exercise exercise : compatibleExercises) {
	            int groupIndex = muscleGroups.indexOf(exercise.getMuscleGroup());
	
	            boolean assignedToDay;
	
	            if (muscleGroups.size() >= profile.getTrainingDays()) {
	                assignedToDay = groupIndex % profile.getTrainingDays() == i;
	            } else {
	                assignedToDay = muscleGroups.get(i % muscleGroups.size()).equals(exercise.getMuscleGroup());
	            }
	
	            boolean muscleAvailable = !previousMuscleGroups.contains(exercise.getMuscleGroup());
	
	            if (assignedToDay && muscleAvailable) {
	                Exercise adaptedExercise = adaptExercise(exercise, profile.getGoal());
	
	                if (session.getTotalDuration() + adaptedExercise.getSets() * 2 <= profile.getSessionDuration()) {
	                    session.addExercise(adaptedExercise);
	                    currentMuscleGroups.add(exercise.getMuscleGroup());
	                    hasExercises = true;
	                }
	            }
	        }
	
	        plan.addSession(days[i], session);
	        previousMuscleGroups = currentMuscleGroups;
	    }
	
	    if (!hasExercises) {
	        throw new IllegalStateException("No s'ha pogut generar una rutina amb exercicis compatibles");
	    }
	
	    return plan;
	}



}