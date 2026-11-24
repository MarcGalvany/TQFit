package controller;


import model.WorkoutPlan;
import view.WorkoutView;

/**
 * Mock object fet a mà que simula la vista (implementa WorkoutView).
 * No té lògica: només guarda el que el controlador li demana mostrar
 * perquè el test ho pugui comprovar.
 */

public class MockWorkoutView implements WorkoutView {
	
	private WorkoutPlan shownPlan;
	private String shownError;
	
	@Override
	public void showWorkoutPlan(WorkoutPlan plan) {
		this.shownPlan = plan;
	}
	
	@Override
	public void showError(String message) {
		this.shownError = message;
	}
	
	public WorkoutPlan getShownPlan() {
		return shownPlan;
	}
	
	public String getShownError() {
        return shownError;
    }
}
