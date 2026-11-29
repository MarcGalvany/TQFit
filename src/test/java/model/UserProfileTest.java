package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;


import org.junit.jupiter.api.Test;

class UserProfileTest {
	
	
	//EDAT CORRECTE
	@Test
	void hauriaDeRebutjarEdatInferiorAlMinim() {
	    assertThrows(IllegalArgumentException.class,
	            () -> new UserProfile(15));				//edat menor de 16 anys
	}
	
	@Test
	void hauriaDeRebutjarEdatSuperiorAlMaxim() {
	    assertThrows(IllegalArgumentException.class, 
	            () -> new UserProfile(81));				//edat major de 80 anys
	}
	
	@Test
	void hauriaDePermetreEdatIntermedia() {
	    UserProfile profile = new UserProfile(22);

	    assertEquals(22, profile.getAge());  //edat intermèdia
	}
	
	@Test
	void hauriaDePermetreEdatMinima() {
	    UserProfile profile = new UserProfile(16);

	    assertEquals(16, profile.getAge());  //edat igual a 16 anys
	}

	@Test
	void hauriaDePermetreEdatMaxima() {
	    UserProfile profile = new UserProfile(80);

	    assertEquals(80, profile.getAge());   //edat igual a 80 anys
	}
	
	
	@Test
	void hauriaDeRebutjarEdatNegativa() {
	    assertThrows(IllegalArgumentException.class,
	            () -> new UserProfile(-1));  //edat negativa
	}

	@Test
	void hauriaDeRebutjarEdatZero() {
	    assertThrows(IllegalArgumentException.class,
	            () -> new UserProfile(0));  //edat = 0
	}
	
	//NIVELL D'EXPERIÈNCIA CORRECTE
	
	@Test 
	void hauriaDeCrearPerfilAmbNivellPrincipiant() {
	    UserProfile profile = new UserProfile(22, Level.BEGINNER);

	    assertEquals(Level.BEGINNER, profile.getLevel()); //Perfil nivell BEGINNER
	}
	
	@Test
	void hauriaDeCrearPerfilAmbNivellIntermedi() {
	    UserProfile profile = new UserProfile(22, Level.INTERMEDIATE);

	    assertEquals(Level.INTERMEDIATE, profile.getLevel());  //Perfil nivell INTERMEDIATE
	}

	@Test
	void hauriaDeCrearPerfilAmbNivellAvancat() {
	    UserProfile profile = new UserProfile(22, Level.ADVANCED);

	    assertEquals(Level.ADVANCED, profile.getLevel());       //Perfil nivell ADVANCED
	}
	
	@Test
	void hauriaDeRebutjarNivellNull() {
	    assertThrows(IllegalArgumentException.class,
	            () -> new UserProfile(22, null));  		//valor null
	}
	
	// OBJECTIU ENTRENAMENT (GOAL) CORRECTE
	
	@Test
	void hauriaDeCrearPerfilAmbObjectiuForca() {
	    UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH);

	    assertEquals(Goal.STRENGTH, profile.getGoal());     //Perfil goal STRENGTH
	}
	
	@Test
	void hauriaDeCrearPerfilAmbObjectiuHipertrofia() {
	    UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.HYPERTROPHY);

	    assertEquals(Goal.HYPERTROPHY, profile.getGoal());		//Perfil goal HYPERTROPHY
	}

	@Test
	void hauriaDeCrearPerfilAmbObjectiuResistencia() {
	    UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.ENDURANCE);

	    assertEquals(Goal.ENDURANCE, profile.getGoal());		//Perfil goal ENDURANCE
	}

	@Test
	void hauriaDeCrearPerfilAmbObjectiuPerduaPes() {
	    UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.WEIGHT_LOSS);

	    assertEquals(Goal.WEIGHT_LOSS, profile.getGoal());		//Perfil goal WEIGHT LOSS
	}
	
	@Test
	void hauriaDeRebutjarObjectiuNull() {
	    assertThrows(IllegalArgumentException.class,
	            () -> new UserProfile(22, Level.BEGINNER, null)); //valor null
	}
	
	//TRAINING DAYS CORRECTE
	
	@Test
	void hauriaDeCrearPerfilAmbDiesEntrenamentValids() {
	    UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 4);

	    assertEquals(4, profile.getTrainingDays());  // 4 dies d'entrenament
	}
	
	@Test
	void hauriaDeRebutjarZeroDiesEntrenament() {
	    assertThrows(IllegalArgumentException.class,
	            () -> new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 0));  //menys de 1 dia
	} 

	@Test
	void hauriaDeRebutjarMesDeSetDiesEntrenament() {
	    assertThrows(IllegalArgumentException.class,
	            () -> new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 8)); // més de 7 dies
	}
	
	@Test
	void hauriaDeRebutjarDiesEntrenamentNegatius() {
	    assertThrows(IllegalArgumentException.class,
	            () -> new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, -1));  //valor negatiu
	}

	@Test
	void hauriaDePermetreUnDiaEntrenament() {
	    UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 1);

	    assertEquals(1, profile.getTrainingDays());   //límit = 1
	}

	@Test
	void hauriaDePermetreSetDiesEntrenament() {
	    UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 7);

	    assertEquals(7, profile.getTrainingDays());  //límit = 7
	}
	
	//DURADA DE LA SESSIÓ CORRECTE
	
	@Test
	void hauriaDeCrearPerfilAmbDuradaSessioValida() {
	    UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 4, 60);

	    assertEquals(60, profile.getSessionDuration());
	}
	
	@Test
	void hauriaDeRebutjarDuradaNegativa() {
	    assertThrows(IllegalArgumentException.class,
	            () -> new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 4, -1)); //valor negatiu
	}

	@Test
	void hauriaDeRebutjarDuradaZero() {
	    assertThrows(IllegalArgumentException.class,
	            () -> new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 4, 0));  //valor = 0
	}

	@Test
	void hauriaDeRebutjarDuradaInferiorAlMinim() {
	    assertThrows(IllegalArgumentException.class,
	            () -> new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 4, 14)); //valor < 15
	}
	
	@Test
	void hauriaDeRebutjarDuradaInferiorAlMaxim() {
	    assertThrows(IllegalArgumentException.class,
	            () -> new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 4, 181)); //valor > 180
	}
	
	@Test
	void hauriaDePermetreDuradaMinima() {
	    UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 4, 15);

	    assertEquals(15, profile.getSessionDuration()); //límit 15 min
	}

	@Test
	void hauriaDePermetreDuradaMaxima() {
	    UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 4, 180);

	    assertEquals(180, profile.getSessionDuration()); // límit 180 min
	}
	
	// MATERIAL DISPONIBLE CORRECTE
	
	@Test
	void hauriaDeCrearPerfilSenseMaterial() {
	    UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 4, 60, Equipment.NO_EQUIPMENT);

	    assertEquals(Equipment.NO_EQUIPMENT, profile.getEquipment()); 
	}
	
	@Test
	void hauriaDeCrearPerfilAmbMaterialDeCasa() {
	    UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 4, 60, Equipment.HOME);

	    assertEquals(Equipment.HOME, profile.getEquipment());
	}

	@Test
	void hauriaDeCrearPerfilAmbMaterialDeGimnas() {
	    UserProfile profile = new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 4, 60, Equipment.GYM);

	    assertEquals(Equipment.GYM, profile.getEquipment());
	}
	
	@Test
	void hauriaDeRebutjarMaterialNull() {
	    assertThrows(IllegalArgumentException.class,
	            () -> new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 4, 60, null)); //valor null
	} 
	
	/**
	 * Data-driven: comprova diferents edats invàlides.
	 */
	@ParameterizedTest
	@ValueSource(ints = {-1, 0, 15, 81, 100})
	void hauriaDeRebutjarEdatsForaDeRang(int age) {
	    assertThrows(IllegalArgumentException.class,
	            () -> new UserProfile(age));
	}
	
	/**
	 * Pairwise testing: prova 36 combinacions dels sis paràmetres
	 * del constructor de UserProfile.
	 */
	@Test
	void hauriaDeCrearPerfilsAmbCombinacionsPairwise() {
	    assertNotNull(new UserProfile(16, Level.BEGINNER, Goal.STRENGTH, 1, 15, Equipment.NO_EQUIPMENT));
	    assertNotNull(new UserProfile(16, Level.BEGINNER, Goal.HYPERTROPHY, 1, 15, Equipment.HOME));
	    assertNotNull(new UserProfile(16, Level.BEGINNER, Goal.ENDURANCE, 1, 15, Equipment.GYM));
	    assertNotNull(new UserProfile(16, Level.BEGINNER, Goal.WEIGHT_LOSS, 1, 15, Equipment.NO_EQUIPMENT));

	    assertNotNull(new UserProfile(16, Level.INTERMEDIATE, Goal.STRENGTH, 3, 180, Equipment.NO_EQUIPMENT));
	    assertNotNull(new UserProfile(16, Level.INTERMEDIATE, Goal.HYPERTROPHY, 3, 180, Equipment.HOME));
	    assertNotNull(new UserProfile(16, Level.INTERMEDIATE, Goal.ENDURANCE, 3, 180, Equipment.GYM));
	    assertNotNull(new UserProfile(16, Level.INTERMEDIATE, Goal.WEIGHT_LOSS, 3, 180, Equipment.NO_EQUIPMENT));

	    assertNotNull(new UserProfile(16, Level.ADVANCED, Goal.STRENGTH, 7, 60, Equipment.NO_EQUIPMENT));
	    assertNotNull(new UserProfile(16, Level.ADVANCED, Goal.HYPERTROPHY, 7, 60, Equipment.HOME));
	    assertNotNull(new UserProfile(16, Level.ADVANCED, Goal.ENDURANCE, 7, 60, Equipment.GYM));
	    assertNotNull(new UserProfile(16, Level.ADVANCED, Goal.WEIGHT_LOSS, 7, 60, Equipment.NO_EQUIPMENT));

	    assertNotNull(new UserProfile(22, Level.BEGINNER, Goal.STRENGTH, 3, 60, Equipment.HOME));
	    assertNotNull(new UserProfile(22, Level.BEGINNER, Goal.HYPERTROPHY, 3, 60, Equipment.GYM));
	    assertNotNull(new UserProfile(22, Level.BEGINNER, Goal.ENDURANCE, 3, 60, Equipment.NO_EQUIPMENT));
	    assertNotNull(new UserProfile(22, Level.BEGINNER, Goal.WEIGHT_LOSS, 3, 60, Equipment.HOME));

	    assertNotNull(new UserProfile(22, Level.INTERMEDIATE, Goal.STRENGTH, 7, 15, Equipment.HOME));
	    assertNotNull(new UserProfile(22, Level.INTERMEDIATE, Goal.HYPERTROPHY, 7, 15, Equipment.GYM));
	    assertNotNull(new UserProfile(22, Level.INTERMEDIATE, Goal.ENDURANCE, 7, 15, Equipment.NO_EQUIPMENT));
	    assertNotNull(new UserProfile(22, Level.INTERMEDIATE, Goal.WEIGHT_LOSS, 7, 15, Equipment.HOME));

	    assertNotNull(new UserProfile(22, Level.ADVANCED, Goal.STRENGTH, 1, 180, Equipment.HOME));
	    assertNotNull(new UserProfile(22, Level.ADVANCED, Goal.HYPERTROPHY, 1, 180, Equipment.GYM));
	    assertNotNull(new UserProfile(22, Level.ADVANCED, Goal.ENDURANCE, 1, 180, Equipment.NO_EQUIPMENT));
	    assertNotNull(new UserProfile(22, Level.ADVANCED, Goal.WEIGHT_LOSS, 1, 180, Equipment.HOME));

	    assertNotNull(new UserProfile(80, Level.BEGINNER, Goal.STRENGTH, 7, 180, Equipment.GYM));
	    assertNotNull(new UserProfile(80, Level.BEGINNER, Goal.HYPERTROPHY, 7, 180, Equipment.NO_EQUIPMENT));
	    assertNotNull(new UserProfile(80, Level.BEGINNER, Goal.ENDURANCE, 7, 180, Equipment.HOME));
	    assertNotNull(new UserProfile(80, Level.BEGINNER, Goal.WEIGHT_LOSS, 7, 180, Equipment.GYM));

	    assertNotNull(new UserProfile(80, Level.INTERMEDIATE, Goal.STRENGTH, 1, 60, Equipment.GYM));
	    assertNotNull(new UserProfile(80, Level.INTERMEDIATE, Goal.HYPERTROPHY, 1, 60, Equipment.NO_EQUIPMENT));
	    assertNotNull(new UserProfile(80, Level.INTERMEDIATE, Goal.ENDURANCE, 1, 60, Equipment.HOME));
	    assertNotNull(new UserProfile(80, Level.INTERMEDIATE, Goal.WEIGHT_LOSS, 1, 60, Equipment.GYM));

	    assertNotNull(new UserProfile(80, Level.ADVANCED, Goal.STRENGTH, 3, 15, Equipment.GYM));
	    assertNotNull(new UserProfile(80, Level.ADVANCED, Goal.HYPERTROPHY, 3, 15, Equipment.NO_EQUIPMENT));
	    assertNotNull(new UserProfile(80, Level.ADVANCED, Goal.ENDURANCE, 3, 15, Equipment.HOME));
	    assertNotNull(new UserProfile(80, Level.ADVANCED, Goal.WEIGHT_LOSS, 3, 15, Equipment.GYM));
	}
	
	
}
