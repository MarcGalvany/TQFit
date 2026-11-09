package model;

public class UserProfile {

    private int age;

    public UserProfile(int age) {
        if (age < 16) {
            throw new IllegalArgumentException(
                    "L'edat mínima és de 16 anys");  //hauriaDeRebutjarEdatInferiorAlMinim()
        }

        this.age = age;
    }

    public int getAge() {
        return age;
    }
}