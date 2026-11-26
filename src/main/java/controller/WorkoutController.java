package controller;

import model.Equipment;
import model.Goal;
import model.Level;
import model.UserProfile;
import model.WorkoutGenerator;
import model.WorkoutPlan;
import view.WorkoutView;

/**
 * Controlador de TQFit: rep les dades de l'usuari des de la vista,
 * crea el perfil, demana la rutina al model i li diu a la vista què ha de mostrar.
 * El generador i la vista es reben per constructor (Inversion of Control)
 * perquè als tests es puguin substituir per mock objects.
 */

public class WorkoutController {
	
	private WorkoutGenerator generator;
	private WorkoutView view;
	
	public WorkoutController(WorkoutGenerator generator, WorkoutView view) {
		
	    if (generator == null || view == null) {
	        throw new IllegalArgumentException("Les dependències no poden ser null");
	    }
	    
		this.generator = generator;
		this.view = view;
	}
	
	// Genera una rutina amb les dades de l'usuari i la mostra a la vista.
    // hauriaDeMostrarLaRutinaGenerada()
	// Si les dades no són vàlides, mostra l'error a la vista en lloc de llançar l'excepció.
    // hauriaDeMostrarErrorSiLesDadesSonInvalides()
	public void generateRoutine(int age,Level level,Goal goal, int trainingDays, int sessionDuration, Equipment equipment) {
		
		try {
			UserProfile profile = new UserProfile(age,level,goal,trainingDays,sessionDuration, equipment);
			WorkoutPlan plan = generator.generateWorkout(profile);
			view.showWorkoutPlan(plan);
		}catch (IllegalArgumentException | IllegalStateException e){
			// IllegalArgumentException: dades del perfil no vàlides.
            // IllegalStateException: el model no pot generar una rutina vàlida.
            // hauriaDeMostrarErrorSiNoEsPotGenerarLaRutina()
			view.showError(e.getMessage());
		}
	}

}
