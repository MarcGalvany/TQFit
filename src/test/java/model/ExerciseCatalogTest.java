package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.*;
class ExerciseCatalogTest {

    // Partició vàlida: afegir un exercici a un catàleg buit.
    // Comprova que, després d'afegir-lo, el catàleg conté exactament aquest exercici.
    @Test
    void hauriaDePermetreAfegirUnExercici() {
        ExerciseCatalog catalog = new ExerciseCatalog();
        Exercise exercise = new Exercise("Sentadilla", "Cames", 3, 12);

        catalog.addExercise(exercise);

        assertEquals(1, catalog.getExercises().size());          // s'ha afegit un exercici
        assertTrue(catalog.getExercises().contains(exercise));   // és l'exercici afegit
    } 
    
    // Partició invàlida: afegir un exercici null.
    // El catàleg ha de rebutjar-lo amb una IllegalArgumentException.
    @Test
    void hauriaDeRebutjarExerciciNull() {
        ExerciseCatalog catalog = new ExerciseCatalog();

        assertThrows(IllegalArgumentException.class,
                () -> catalog.addExercise(null));
    }
    
    // Partició invàlida: afegir un exercici amb un nom que ja existeix al catàleg.        
    // Dos exercicis amb el mateix nom es consideren duplicats encara que siguin objectes diferents.
    @Test
    void hauriaDeRebutjarExerciciDuplicat() {
        ExerciseCatalog catalog = new ExerciseCatalog();
        catalog.addExercise(new Exercise("Sentadilla", "Cames", 3, 12));

        assertThrows(IllegalArgumentException.class,
                () -> catalog.addExercise(new Exercise("Sentadilla", "Cames", 4, 10)));
    }
    
    // Encapsulament: la llista retornada per getExercises() no es pot modificar des de fora.
    // Així no es poden saltar les validacions d'addExercise (null i duplicats).
    @Test
    void hauriaDeRetornarLlistaNoModificable() {
        ExerciseCatalog catalog = new ExerciseCatalog();
        Exercise exercise = new Exercise("Sentadilla", "Cames", 3, 12);

        assertThrows(UnsupportedOperationException.class,
                () -> catalog.getExercises().add(exercise));
    }
    
    // Mock object (Mockito) d'Exercise: dos mocks amb el mateix nom → el catàleg
    // ha de detectar el duplicat consultant el nom (verify sobre getName).
    @Test
    void hauriaDeRebutjarDuplicatAmbExercicisMock() {
        ExerciseCatalog catalog = new ExerciseCatalog();
        Exercise primer = mock(Exercise.class);
        Exercise segon = mock(Exercise.class);
        when(primer.getName()).thenReturn("Sentadilla");
        when(segon.getName()).thenReturn("Sentadilla");

        catalog.addExercise(primer);

        assertThrows(IllegalArgumentException.class, () -> catalog.addExercise(segon));
        verify(primer).getName();
    }
    
    // Loop testing (bucle simple d'addExercise): diverses iteracions.
    // Amb 3 exercicis al catàleg, el bucle de duplicats recorre els 3 abans d'afegir el 4t.
    @Test
    void hauriaDAfegirExerciciAmbDiversosAlCataleg() {
        ExerciseCatalog catalog = new ExerciseCatalog();
        catalog.addExercise(new Exercise("Sentadilla", "Cames", 3, 12));
        catalog.addExercise(new Exercise("Flexions", "Pit", 3, 12));
        catalog.addExercise(new Exercise("Planxa", "Abdomen", 3, 12));

        catalog.addExercise(new Exercise("Burpees", "Cos sencer", 3, 12));

        assertEquals(4, catalog.getExercises().size());
    }
}
