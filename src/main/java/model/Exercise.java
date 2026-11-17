
package model;

public class Exercise {

    private String name;
    private String muscleGroup;
    private int sets;
    private int repetitions;
    private Level level;
    private Equipment equipment;
    
    // Constructor original: manté la compatibilitat amb els tests antics
    public Exercise(String name, String muscleGroup, int sets, int repetitions) {
        this(name, muscleGroup, sets, repetitions, Level.BEGINNER, Equipment.NO_EQUIPMENT);
    }

    // Nou constructor amb nivell i material
    public Exercise(String name, String muscleGroup, int sets, int repetitions, Level level, Equipment equipment) {
    	
    	if(name == null ||name.isBlank()) {
    		throw new
    		IllegalArgumentException("El nom de L'exercici no pot estar buit");			// hauriaDeRebutjarNomEnBlanc()
    	}
    	
    	if (muscleGroup == null || muscleGroup.isBlank()) {
    	    throw new IllegalArgumentException(
    	        "El grup muscular no pot estar buit");  //hauriaDeRebutjarGrupMuscularEnBlanc()
    	}
    	
    	if (sets <= 0) {
			throw new 
			IllegalArgumentException("El nombre de sèries ha de ser més gran que 0");   // hauriaDeRebutjarSeriesZero() && hauriadeRebutjarSeriesNegatives()
		}
    	
    	if (repetitions <= 0) {
			throw new 
			IllegalArgumentException("El nombre de repeticions ha de ser positiu");   // hauriaDeRebutjarRepeticionsNegatives && hauriaDeRebutjarRepeticionsZero()
		}
    	
    	if (level == null) {
    	    throw new IllegalArgumentException("El nivell no pot ser nul");
    	}

    	if (equipment == null) {
    	    throw new IllegalArgumentException("El material no pot ser nul");
    	}
    	
        this.name = name;
        this.muscleGroup = muscleGroup;
        this.sets = sets;
        this.repetitions = repetitions;
        this.level = level;
        this.equipment = equipment;
    }

    public String getName() {
        return name;
    }

    public String getMuscleGroup() {
        return muscleGroup;
    }

    public int getSets() {
        return sets;
    }

    public int getRepetitions() {
        return repetitions;
    }
    
    public Level getLevel() {
        return level;
    }

    public Equipment getEquipment() {
        return equipment;
    }
}

