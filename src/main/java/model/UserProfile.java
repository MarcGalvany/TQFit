package model;

public class UserProfile {

    private int age;

    public UserProfile(int age) {
    	if (age < 16 || age > 80) {
    	    throw new IllegalArgumentException(
    	            "L'edat ha d'estar entre 16 i 80 anys"); // hauriaDeRebutjarEdatSuperiorAlMaxim() && hauriaDeRebutjarEdatInferiorAlMinim()
    	}

        this.age = age;
    }

    public int getAge() {
        return age;
    }
}