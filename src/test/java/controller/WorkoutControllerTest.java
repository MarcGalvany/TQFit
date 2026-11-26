package controller;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import model.UserProfile;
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
    
    // Cas de fracàs del model: el generador no pot crear una rutina vàlida
    // (IllegalStateException). El controlador ha d'informar del fracàs a la vista.
    // Mock object: MockWorkoutGenerator configurat per llançar l'excepció.
    @Test
    void hauriaDeMostrarErrorSiNoEsPotGenerarLaRutina() {
    	MockWorkoutGenerator generator = new MockWorkoutGenerator(
                new IllegalStateException("No s'ha pogut generar una rutina"));  // error a la rutina
        MockWorkoutView view = new MockWorkoutView();
        WorkoutController controller = new WorkoutController(generator, view);
        
        controller.generateRoutine(22, Level.BEGINNER, Goal.STRENGTH, 3, 60, Equipment.GYM);
        
        assertEquals("No s'ha pogut generar una rutina", view.getShownError());
        assertNull(view.getShownPlan());
    }
    
 // Expectation sobre el mock: el controlador ha de construir el perfil amb les dades exactes rebudes de la vista i passar-lo al generador.
    @Test
    void hauriaDePassarElPerfilCorrecteAlGenerador() {
        MockWorkoutGenerator generator = new MockWorkoutGenerator(new WorkoutPlan());
        MockWorkoutView view = new MockWorkoutView();
        WorkoutController controller = new WorkoutController(generator, view);
        
        controller.generateRoutine(30, Level.ADVANCED,Goal.HYPERTROPHY, 5, 90, Equipment.HOME);
        
        UserProfile profile = generator.getReceivedProfile();
        assertEquals(30, profile.getAge());
        assertEquals(Level.ADVANCED, profile.getLevel());
        assertEquals(Goal.HYPERTROPHY, profile.getGoal());
        assertEquals(5, profile.getTrainingDays());
        assertEquals(90, profile.getSessionDuration());
        assertEquals(Equipment.HOME, profile.getEquipment());
    }
    

	/**
	 * Comprova que el controlador rebutja un generador nul.
	 */
	@Test
	void hauriaDeRebutjarGeneradorNull() {
	    MockWorkoutView view = new MockWorkoutView();
	
	    assertThrows(IllegalArgumentException.class,
	            () -> new WorkoutController(null, view));
	}
	
	/**
	 * Comprova que el controlador rebutja una vista nul·la.
	 */
	@Test
	void hauriaDeRebutjarViewNull() {
	    MockWorkoutGenerator generator = new MockWorkoutGenerator((WorkoutPlan) null);

	    assertThrows(IllegalArgumentException.class,
	            () -> new WorkoutController(generator, null));
	}
	
	/**
	 * Comprova que es mostra el missatge exacte quan l'edat és inferior al mínim.
	 */
	@Test
	void hauriaDeMostrarMissatgeCorrectePerEdatInvalida() {
	    MockWorkoutGenerator generator = new MockWorkoutGenerator((WorkoutPlan) null);
	    MockWorkoutView view = new MockWorkoutView();
	    WorkoutController controller = new WorkoutController(generator, view);

	    controller.generateRoutine(15, Level.BEGINNER, Goal.STRENGTH, 3, 60, Equipment.GYM);

	    assertEquals("L'edat ha d'estar entre 16 i 80 anys", view.getShownError());
	}


}
