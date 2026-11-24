package controller;

import model.ExerciseCatalog;
import model.UserProfile;
import model.WorkoutGenerator;
import model.WorkoutPlan;

/**
 * Mock object fet a mà del generador de rutines (hereta de WorkoutGenerator).
 * Retorna sempre la rutina indicada, o llança l'excepció indicada,
 * i guarda el perfil rebut. No executa la lògica real del generador.
 */

public class MockWorkoutGenerator extends WorkoutGenerator{
	
	private WorkoutPlan planToReturn;
    private RuntimeException exceptionToThrow;
    private UserProfile receivedProfile;
        
    public MockWorkoutGenerator(WorkoutPlan planToReturn) {
        super(new ExerciseCatalog());
        this.planToReturn = planToReturn;
    }
    
    public MockWorkoutGenerator(RuntimeException exceptionToThrow) {
        super(new ExerciseCatalog());
        this.exceptionToThrow = exceptionToThrow;
    }
    
    @Override
    public WorkoutPlan generateWorkout(UserProfile profile) {
    	this.receivedProfile = profile;
    	if(exceptionToThrow != null) {
    		throw exceptionToThrow;
    	}
    	
    	return planToReturn;
    }
    
    public UserProfile getReceivedProfile() {
    	return receivedProfile;
    }
    
}
