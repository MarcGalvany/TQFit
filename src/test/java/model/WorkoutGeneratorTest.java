package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

import java.util.List;

class WorkoutGeneratorTest {

    /**
     * Comprova que es pot generar una rutina a partir
     * d'un perfil d'usuari i un catàleg d'exercicis.
     */
    @Test
    void hauriaDeGenerarRutinaAmbPerfilValid() {
        ExerciseCatalog catalog = new ExerciseCatalog();
        catalog.addExercise(new Exercise("Flexions", "Pit", 3, 12, Level.BEGINNER, Equipment.NO_EQUIPMENT));

        UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 1, 60, Equipment.NO_EQUIPMENT);

        WorkoutGenerator generator = new WorkoutGenerator(catalog);

        WorkoutPlan plan = generator.generateWorkout(profile);

        assertNotNull(plan);
        assertEquals(1, plan.getSessions().size());
    }
    
    /**
     * Comprova que la rutina generada conté exercicis
     * disponibles al catàleg i compatibles amb el perfil.
     */
    @Test
    void hauriaDeIncloureExercicisDelCataleg() {
        ExerciseCatalog catalog = new ExerciseCatalog();

        Exercise flexions = new Exercise("Flexions", "Pit", 3, 12, Level.BEGINNER, Equipment.NO_EQUIPMENT);

        catalog.addExercise(flexions);

        UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 1, 60, Equipment.NO_EQUIPMENT);

        WorkoutGenerator generator = new WorkoutGenerator(catalog);

        WorkoutPlan plan = generator.generateWorkout(profile);

        assertEquals("Flexions", plan.getSessions().get(0).getExercises().get(0).getName());
    }
    
    /**
     * Comprova que el generador exclou els exercicis amb un nivell
     * superior al nivell de l'usuari.
     */
    @Test
    void hauriaDeFiltrarExercicisPerNivell() {
        ExerciseCatalog catalog = new ExerciseCatalog();

        Exercise flexions = new Exercise("Flexions", "Pit", 3, 12, Level.BEGINNER, Equipment.NO_EQUIPMENT);
        Exercise dominades = new Exercise("Dominades", "Esquena", 3, 8, Level.ADVANCED, Equipment.NO_EQUIPMENT);

        catalog.addExercise(flexions);
        catalog.addExercise(dominades);

        UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 1, 60, Equipment.NO_EQUIPMENT);

        WorkoutGenerator generator = new WorkoutGenerator(catalog);
        WorkoutPlan plan = generator.generateWorkout(profile);

        assertTrue(plan.getSessions().get(0).getExercises().stream().anyMatch(e -> e.getName().equals("Flexions")));
        assertFalse(plan.getSessions().get(0).getExercises().stream().anyMatch(e -> e.getName().equals("Dominades")));
    }
    
    /**
     * Comprova que el generador exclou els exercicis que requereixen
     * material no disponible per a l'usuari.
     */
    @Test
    void hauriaDeFiltrarExercicisPerMaterial() {
        ExerciseCatalog catalog = new ExerciseCatalog();

        Exercise flexions = new Exercise("Flexions", "Pit", 3, 12, Level.BEGINNER, Equipment.NO_EQUIPMENT);
        Exercise pressBanca = new Exercise("Press banca", "Pit", 3, 10, Level.BEGINNER, Equipment.GYM);

        catalog.addExercise(flexions);
        catalog.addExercise(pressBanca);

        UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 1, 60, Equipment.NO_EQUIPMENT);

        WorkoutGenerator generator = new WorkoutGenerator(catalog);
        WorkoutPlan plan = generator.generateWorkout(profile);

        assertTrue(plan.getSessions().get(0).getExercises().stream().anyMatch(e -> e.getName().equals("Flexions")));
        assertFalse(plan.getSessions().get(0).getExercises().stream().anyMatch(e -> e.getName().equals("Press banca")));
    }
    
    /**
     * Comprova que els exercicis generats per a un objectiu de força
     * tenen 4 sèries i 5 repeticions.
     */
    @Test
    void hauriaDAdaptarExercicisPerObjectiuForca() {
        ExerciseCatalog catalog = new ExerciseCatalog();
        catalog.addExercise(new Exercise("Flexions", "Pit", 3, 12, Level.BEGINNER, Equipment.NO_EQUIPMENT));

        UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 1, 60, Equipment.NO_EQUIPMENT);

        WorkoutGenerator generator = new WorkoutGenerator(catalog);
        WorkoutPlan plan = generator.generateWorkout(profile);

        Exercise generatedExercise = plan.getSessions().get(0).getExercises().get(0);

        assertEquals(4, generatedExercise.getSets());
        assertEquals(5, generatedExercise.getRepetitions());
    }
    
    /**
     * Comprova que els exercicis generats per a un objectiu d'hipertrofia
     * tenen 3 sèries i 10 repeticions.
     */
    @Test
    void hauriaDAdaptarExercicisPerObjectiuHipertrofia() {
        ExerciseCatalog catalog = new ExerciseCatalog();
        catalog.addExercise(new Exercise("Flexions", "Pit", 3, 12, Level.BEGINNER, Equipment.NO_EQUIPMENT));

        UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.HYPERTROPHY, 1, 60, Equipment.NO_EQUIPMENT);

        WorkoutGenerator generator = new WorkoutGenerator(catalog);
        WorkoutPlan plan = generator.generateWorkout(profile);

        Exercise generatedExercise = plan.getSessions().get(0).getExercises().get(0);

        assertEquals(3, generatedExercise.getSets());
        assertEquals(10, generatedExercise.getRepetitions());
    } 
    
    /**
     * Comprova que els exercicis generats per a un objectiu de resistència
     * tenen 3 sèries i 18 repeticions.
     */
    @Test
    void hauriaDAdaptarExercicisPerObjectiuResistencia() {
        ExerciseCatalog catalog = new ExerciseCatalog();
        catalog.addExercise(new Exercise("Flexions", "Pit", 3, 12, Level.BEGINNER, Equipment.NO_EQUIPMENT));

        UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.ENDURANCE, 1, 60, Equipment.NO_EQUIPMENT);

        WorkoutGenerator generator = new WorkoutGenerator(catalog);
        WorkoutPlan plan = generator.generateWorkout(profile);

        Exercise generatedExercise = plan.getSessions().get(0).getExercises().get(0);

        assertEquals(3, generatedExercise.getSets());
        assertEquals(18, generatedExercise.getRepetitions());
    }
    
    /**
     * Comprova que els exercicis generats per a un objectiu de pèrdua de pes
     * tenen 3 sèries i 15 repeticions.
     */
    @Test
    void hauriaDAdaptarExercicisPerObjectiuPerduaPes() {
        ExerciseCatalog catalog = new ExerciseCatalog();
        catalog.addExercise(new Exercise("Flexions", "Pit", 3, 12, Level.BEGINNER, Equipment.NO_EQUIPMENT));

        UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.WEIGHT_LOSS, 1, 60, Equipment.NO_EQUIPMENT);

        WorkoutGenerator generator = new WorkoutGenerator(catalog);
        WorkoutPlan plan = generator.generateWorkout(profile);

        Exercise generatedExercise = plan.getSessions().get(0).getExercises().get(0);

        assertEquals(3, generatedExercise.getSets());
        assertEquals(15, generatedExercise.getRepetitions());
    }
    
    /**
     * Comprova que el generador crea tantes sessions com dies
     * d'entrenament indica el perfil de l'usuari.
     */
    @Test
    void hauriaDeGenerarTantesSessionsComDiesEntrenament() {
        ExerciseCatalog catalog = new ExerciseCatalog();
        catalog.addExercise(new Exercise("Flexions", "Pit", 3, 12, Level.BEGINNER, Equipment.NO_EQUIPMENT));

        UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 3, 60, Equipment.NO_EQUIPMENT);

        WorkoutGenerator generator = new WorkoutGenerator(catalog);
        WorkoutPlan plan = generator.generateWorkout(profile);

        assertEquals(3, plan.getSessions().size());
    }
    
    /**
     * Comprova que el generador evita entrenar el mateix grup muscular
     * en dos dies consecutius.
     */
    @Test
    void hauriaDEvitarRepetirGrupMuscularEnDiesConsecutius() {
        ExerciseCatalog catalog = new ExerciseCatalog();
        catalog.addExercise(new Exercise("Flexions", "Pit", 3, 12, Level.BEGINNER, Equipment.NO_EQUIPMENT));

        UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 2, 60, Equipment.NO_EQUIPMENT);

        WorkoutGenerator generator = new WorkoutGenerator(catalog);
        WorkoutPlan plan = generator.generateWorkout(profile);

        assertTrue(plan.getSessions().get(0).getExercises().stream().anyMatch(e -> e.getMuscleGroup().equals("Pit")));
        assertFalse(plan.getSessions().get(1).getExercises().stream().anyMatch(e -> e.getMuscleGroup().equals("Pit")));
    }
    
    /**
     * Comprova que el generador no supera la durada màxima
     * disponible per a una sessió d'entrenament.
     */
    @Test
    void hauriaDeRespectarDuradaMaximaSessio() {
        ExerciseCatalog catalog = new ExerciseCatalog();
        catalog.addExercise(new Exercise("Flexions", "Pit", 3, 12, Level.BEGINNER, Equipment.NO_EQUIPMENT));
        catalog.addExercise(new Exercise("Esquat", "Cames", 3, 12, Level.BEGINNER, Equipment.NO_EQUIPMENT));

        UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 1, 15, Equipment.NO_EQUIPMENT);

        WorkoutGenerator generator = new WorkoutGenerator(catalog);
        WorkoutPlan plan = generator.generateWorkout(profile);

        assertTrue(plan.getSessions().get(0).getTotalDuration() <= 15);
    }
    
    /**
     * Comprova que el generador informa quan no hi ha exercicis
     * compatibles amb el perfil de l'usuari.
     */
    @Test
    void hauriaDeRebutjarCatalegSenseExercicisCompatibles() {
        ExerciseCatalog catalog = new ExerciseCatalog();
        catalog.addExercise(new Exercise("Dominades", "Esquena", 3, 12, Level.ADVANCED, Equipment.GYM));

        UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 1, 60, Equipment.NO_EQUIPMENT);

        WorkoutGenerator generator = new WorkoutGenerator(catalog);

        assertThrows(IllegalStateException.class, () -> generator.generateWorkout(profile));
    }
    
    /**
     * Comprova que el generador rebutja un perfil d'usuari nul.
     */
    @Test
    void hauriaDeRebutjarPerfilNull() {
        ExerciseCatalog catalog = new ExerciseCatalog();
        WorkoutGenerator generator = new WorkoutGenerator(catalog);

        assertThrows(IllegalArgumentException.class, () -> generator.generateWorkout(null));
    }
    
    /**
     * Comprova que el generador distribueix els grups musculars
     * entre diferents sessions d'entrenament.
     */
    @Test
    void hauriaDeDistribuirGrupsMuscularsEntreSessions() {
        ExerciseCatalog catalog = new ExerciseCatalog();

        catalog.addExercise(new Exercise("Flexions", "Pit", 3, 12, Level.BEGINNER, Equipment.NO_EQUIPMENT));
        catalog.addExercise(new Exercise("Dominades", "Esquena", 3, 8, Level.BEGINNER, Equipment.NO_EQUIPMENT));

        UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 2, 60, Equipment.NO_EQUIPMENT);

        WorkoutGenerator generator = new WorkoutGenerator(catalog);
        WorkoutPlan plan = generator.generateWorkout(profile);

        assertFalse(plan.getSessions().get(0).getExercises().isEmpty());
        assertFalse(plan.getSessions().get(1).getExercises().isEmpty());

        assertNotEquals(
                plan.getSessions().get(0).getExercises().get(0).getMuscleGroup(),
                plan.getSessions().get(1).getExercises().get(0).getMuscleGroup());
    }
    

	/**
	 * Comprova que el generador rebutja un catàleg nul.
	 */
	@Test
	void hauriaDeRebutjarCatalegNull() {
	    assertThrows(IllegalArgumentException.class, () -> new WorkoutGenerator(null));
	}
	
	
	/**
	 * Comprova que el generador reparteix els grups musculars
	 * encara que hi hagi diversos exercicis del mateix grup.
	 */
	@Test
	void hauriaDeRepartirExercicisEncaraQueHiHagiGrupsRepetitsAlCataleg() {
	    ExerciseCatalog catalog = new ExerciseCatalog();
	
	    catalog.addExercise(new Exercise("Flexions", "Pit", 3, 12, Level.BEGINNER, Equipment.NO_EQUIPMENT));
	    catalog.addExercise(new Exercise("Press", "Pit", 3, 10, Level.BEGINNER, Equipment.NO_EQUIPMENT));
	    catalog.addExercise(new Exercise("Dominades", "Esquena", 3, 8, Level.BEGINNER, Equipment.NO_EQUIPMENT));
	
	    UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 2, 60, Equipment.NO_EQUIPMENT);
	
	    WorkoutGenerator generator = new WorkoutGenerator(catalog);
	    WorkoutPlan plan = generator.generateWorkout(profile);
	
	    assertFalse(plan.getSessions().get(0).getExercises().isEmpty());
	    assertFalse(plan.getSessions().get(1).getExercises().isEmpty());
	}
	

	/**
	 * Comprova que es poden omplir tres sessions amb dos grups musculars,
	 * repetint un grup només quan no és en dies consecutius.
	 */
	@Test
	void hauriaDOmplirTresSessionsAmbDosGrupsMusculars() {
	    ExerciseCatalog catalog = new ExerciseCatalog();
	
	    catalog.addExercise(new Exercise("Flexions", "Pit", 3, 12, Level.BEGINNER, Equipment.NO_EQUIPMENT));
	    catalog.addExercise(new Exercise("Dominades", "Esquena", 3, 8, Level.BEGINNER, Equipment.NO_EQUIPMENT));
	
	    UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 3, 60, Equipment.NO_EQUIPMENT);
	
	    WorkoutGenerator generator = new WorkoutGenerator(catalog);
	    WorkoutPlan plan = generator.generateWorkout(profile);
	
	    assertEquals(3, plan.getSessions().size());
	
	    for (WorkoutSession session : plan.getSessions()) {
	        assertFalse(session.getExercises().isEmpty());
	    }
	
	    String firstGroup = plan.getSessions().get(0).getExercises().get(0).getMuscleGroup();
	    String secondGroup = plan.getSessions().get(1).getExercises().get(0).getMuscleGroup();
	    String thirdGroup = plan.getSessions().get(2).getExercises().get(0).getMuscleGroup();
	
	    assertNotEquals(firstGroup, secondGroup);
	    assertNotEquals(secondGroup, thirdGroup);
	}
	

	/**
	 * Comprova que un usuari amb accés a gimnàs pot fer exercicis
	 * que requereixen aquest material.
	 */
	@Test
	void hauriaDePermetreExercicisDeGimnasAmbMaterialGym() {
	    ExerciseCatalog catalog = new ExerciseCatalog();
	    catalog.addExercise(new Exercise("Press banca", "Pit", 3, 10, Level.BEGINNER, Equipment.GYM));
	
	    UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.HYPERTROPHY, 1, 60, Equipment.GYM);
	
	    WorkoutGenerator generator = new WorkoutGenerator(catalog);
	    WorkoutPlan plan = generator.generateWorkout(profile);
	
	    assertFalse(plan.getSessions().get(0).getExercises().isEmpty());
	}
	

	/**
	 * Comprova que un usuari amb equipament HOME no pot fer
	 * exercicis que requereixen material de gimnàs.
	 */
	@Test
	void hauriaDeRebutjarExercicisDeGimnasAmbMaterialHome() {
	    ExerciseCatalog catalog = new ExerciseCatalog();
	    catalog.addExercise(new Exercise("Press banca", "Pit", 3, 10, Level.BEGINNER, Equipment.GYM));
	
	    UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.HYPERTROPHY, 1, 60, Equipment.HOME);
	
	    WorkoutGenerator generator = new WorkoutGenerator(catalog);
	
	    assertThrows(IllegalStateException.class, () -> generator.generateWorkout(profile));
	}
	

	/**
	 * Comprova que un usuari amb equipament HOME pot fer
	 * exercicis que requereixen material HOME.
	 */
	@Test
	void hauriaDePermetreExercicisAmbMaterialHome() {
	    ExerciseCatalog catalog = new ExerciseCatalog();
	    catalog.addExercise(new Exercise("Flexions", "Pit", 3, 12, Level.BEGINNER, Equipment.HOME));
	
	    UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.HYPERTROPHY, 1, 60, Equipment.HOME);
	
	    WorkoutGenerator generator = new WorkoutGenerator(catalog);
	    WorkoutPlan plan = generator.generateWorkout(profile);
	
	    assertFalse(plan.getSessions().get(0).getExercises().isEmpty());
	}

    // Mock object (Mockito) de ExerciseCatalog: aïllem el generador del catàleg real.
    // El mock retorna un únic exercici compatible i comprovem que el generador
    // consulta el catàleg (expectation amb verify).
    @Test
    void hauriaDeGenerarRutinaAmbCatalegMock() {
        ExerciseCatalog catalog = mock(ExerciseCatalog.class);
        Exercise flexions = new Exercise("Flexions", "Pit", 3, 12, Level.BEGINNER, Equipment.NO_EQUIPMENT);
        when(catalog.getExercises()).thenReturn(List.of(flexions));

        UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 1, 60, Equipment.NO_EQUIPMENT);
        WorkoutPlan plan = new WorkoutGenerator(catalog).generateWorkout(profile);

        assertEquals("Flexions", plan.getSessions().get(0).getExercises().get(0).getName());
        verify(catalog).getExercises();
    }

    // Mock object (Mockito): catàleg buit → no es pot generar rutina → IllegalStateException.
    @Test
    void hauriaDeFallarAmbCatalegMockBuit() {
        ExerciseCatalog catalog = mock(ExerciseCatalog.class);
        when(catalog.getExercises()).thenReturn(List.of());

        UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 1, 60, Equipment.NO_EQUIPMENT);

        assertThrows(IllegalStateException.class,
                () -> new WorkoutGenerator(catalog).generateWorkout(profile));
    }




}
