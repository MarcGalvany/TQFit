
package model;

public class Exercise {

    private String name;
    private String muscleGroup;
    private int sets;
    private int repetitions;

    public Exercise(String name, String muscleGroup, int sets, int repetitions) {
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

