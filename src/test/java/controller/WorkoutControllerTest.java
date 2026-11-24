package controller;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import model.Equipment;
import model.Goal;
import model.Level;
import model.WorkoutPlan;

class WorkoutControllerTest {

	// Partició vàlida: dades correctes → el controlador envia la rutina generada a la vista.
    // Mock objects (fets a mà): MockWorkoutGenerator retorna una rutina fixa
    // i MockWorkoutView simula la vista.
	@Test
	void hauriaDeMostrarLaRutinaGenerada() {
		WorkoutPlan plan = new WorkoutPlan();
		MockWorkoutGenerator generator = new MockWorkoutGenerator(plan);
		MockWorkoutView view = new MockWorkoutView();
		WorkoutController controller = new WorkoutController(generator,view);
		
		controller.generateRoutine(22,Level.BEGINNER,Goal.STRENGTH,3,60,Equipment.GYM);
		assertSame(plan, view.getShownPlan());
	}
	
	// Partició invàlida: edat fora de rang (15 < 16) → el perfil no es pot crear.
    // El controlador no ha de petar: ha de dir a la vista que mostri un error
    // i no ha de mostrar cap rutina.
    @Test
    void hauriaDeMostrarErrorSiLesDadesSonInvalides() {
        MockWorkoutGenerator generator = new MockWorkoutGenerator(new WorkoutPlan());
        MockWorkoutView view = new MockWorkoutView();
        WorkoutController controller = new WorkoutController(generator, view);

        controller.generateRoutine(15, Level.BEGINNER, Goal.STRENGTH, 3, 60, Equipment.GYM);

        assertNotNull(view.getShownError());   // s'ha mostrat un error
        assertNull(view.getShownPlan());       // no s'ha mostrat cap rutina
        
    }

}
