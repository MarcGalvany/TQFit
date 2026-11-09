
package model;

public class Exercise {

    private String name;
    private String muscleGroup;
    private int sets;
    private int repetitions;

    public Exercise(String name, String muscleGroup, int sets, int repetitions) {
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
    	
        this.name = name;
        this.muscleGroup = muscleGroup;
        this.sets = sets;
        this.repetitions = repetitions;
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
}

