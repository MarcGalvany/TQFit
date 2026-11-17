package model;

public class UserProfile {

    private int age;
    private int trainingDays;
    private int sessionDuration;
    private Level level;
    private Goal goal;
    private Equipment equipment;
    
    //CONSTRUCTORS
    public UserProfile(int age) {

        if (age < 16 || age > 80) {
            throw new IllegalArgumentException(
                    "L'edat ha d'estar entre 16 i 80 anys"); 
                    // hauriaDeRebutjarEdatSuperiorAlMaxim() && hauriaDeRebutjarEdatInferiorAlMinim()
        }

        this.age = age;
    }

    public UserProfile(int age, Level level) {
        this(age);

        if (level == null) {
            throw new IllegalArgumentException(
                    "El nivell no pot ser nul"); // hauriaDeRebutjarNivellNull()
        }

        this.level = level;
    }
    
    public UserProfile(int age, Level level, Goal goal) {
        this(age, level);

        if (goal == null) {
            throw new IllegalArgumentException(
                    "L'objectiu d'entrenament no pot ser nul");  // hauriaDeRebutjarObjectiuNull() 
        }

        this.goal = goal;
    }
    
    public UserProfile(int age, Level level, Goal goal, int trainingDays) {
        this(age, level, goal);

        if (trainingDays < 1 || trainingDays > 7) {
            throw new IllegalArgumentException(
                    "Els dies d'entrenament han d'estar entre 1 i 7");
            		// hauriaDeRebutjarMesDeSetDiesEntrenament() && hauriaDeRebutjarZeroDiesEntrenament()
        }

        this.trainingDays = trainingDays;
    }
    
    public UserProfile(int age, Level level, Goal goal, int trainingDays, int sessionDuration) {
		this(age, level, goal, trainingDays);
		
		if (sessionDuration < 15 || sessionDuration > 180) {
		 throw new IllegalArgumentException(
		         "La durada de la sessió ha d'estar entre 15 i 180 minuts");
		}
		
		this.sessionDuration = sessionDuration;
	}
    
    public UserProfile(int age, Level level, Goal goal, int trainingDays, int sessionDuration, Equipment equipment) {
		this(age, level, goal, trainingDays, sessionDuration);
		
	    if (equipment == null) {
	        throw new IllegalArgumentException("El material disponible no pot ser nul");
	    }
		this.equipment = equipment;
	}
    
    
    //GETTERS
    public int getAge() {
        return age;
    }

    public Level getLevel() {
        return level;
    }
    
    public Goal getGoal() {
        return goal;
    }
    
    public int getTrainingDays() {
        return trainingDays;
    }
    
    public int getSessionDuration() {
        return sessionDuration;
    }
    
    public Equipment getEquipment() {
        return equipment;
    }
}