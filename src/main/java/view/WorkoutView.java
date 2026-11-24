package view;

import model.WorkoutPlan;

/**
 * Interfície que ha d'implementar qualsevol vista de TQFit.
 * Permet que el controlador no depengui d'una vista concreta
 * i que als tests es pugui substituir per un mock object.
 */

public interface WorkoutView {

	void showWorkoutPlan(WorkoutPlan plan); // mostra rutina del usuari
	
	void showError(String message);
}
