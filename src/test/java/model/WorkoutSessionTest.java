package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.mockito.Mockito.*;
class WorkoutSessionTest {

    // Partició vàlida: afegir un exercici a una sessió buida amb temps suficient.
    // Comprova que la sessió conté exactament aquest exercici.
    @Test
    void hauriaDePermetreAfegirUnExercici() {
        WorkoutSession session = new WorkoutSession(60);
        Exercise exercise = new Exercise("Sentadilla", "Cames", 3, 12);

        session.addExercise(exercise);

        assertEquals(1, session.getExercises().size());
        assertTrue(session.getExercises().contains(exercise));
    } 
    
    // Partició invàlida: afegir un exercici null a la sessió.
    @Test
    void hauriaDeRebutjarExerciciNull() {
        WorkoutSession session = new WorkoutSession(60);

        assertThrows(IllegalArgumentException.class,
                () -> session.addExercise(null));
    }
    
    // Partició invàlida: afegir un exercici amb un nom que ja és a la sessió.
    // Regla: no hi pot haver exercicis duplicats dins d'una mateixa sessió.
    @Test
    void hauriaDeRebutjarExerciciDuplicat() {
        WorkoutSession session = new WorkoutSession(60);
        session.addExercise(new Exercise("Sentadilla", "Cames", 3, 12));

        assertThrows(IllegalArgumentException.class,
                () -> session.addExercise(new Exercise("Sentadilla", "Cames", 4, 10)));
    }
    
 // Càlcul de la durada: cada sèrie compta 2 minuts (inclou descans).
    // Dos exercicis de 3 i 4 sèries → (3 + 4) * 2 = 14 minuts.
    @Test
    void hauriaDeCalcularDuradaTotal() {
        WorkoutSession session = new WorkoutSession(60);
        session.addExercise(new Exercise("Sentadilla", "Cames", 3, 12));
        session.addExercise(new Exercise("Flexions", "Pit", 4, 10));

        assertEquals(14, session.getTotalDuration());
    }
    
    // Partició invàlida: afegir un exercici que fa superar la durada màxima.
    // Màxim 20 min: 6 sèries (12 min) + 5 sèries (10 min) = 22 min > 20 → s'ha de rebutjar.
    @Test
    void hauriaDeRebutjarExerciciQueSuperaDuradaMaxima() {
        WorkoutSession session = new WorkoutSession(20);
        session.addExercise(new Exercise("Sentadilla", "Cames", 6, 12));

        assertThrows(IllegalArgumentException.class,
                () -> session.addExercise(new Exercise("Flexions", "Pit", 5, 10)));
    }
    
    // Valor límit: la durada total és exactament igual a la màxima → s'ha d'acceptar.
    // Màxim 20 min: 6 sèries (12 min) + 4 sèries (8 min) = 20 min.
    @Test
    void hauriaDePermetreDuradaIgualALaMaxima() {
        WorkoutSession session = new WorkoutSession(20);
        session.addExercise(new Exercise("Sentadilla", "Cames", 6, 12));
        session.addExercise(new Exercise("Flexions", "Pit", 4, 10));

        assertEquals(20, session.getTotalDuration());
    }
    
    // Loop testing (getTotalDuration): 0 iteracions del bucle.
    // Una sessió buida ha de tenir durada 0.
    @Test
    void hauriaDeTenirDuradaZeroSiEsBuida() {
        WorkoutSession session = new WorkoutSession(60);

        assertEquals(0, session.getTotalDuration());
    }

    // Loop testing (getTotalDuration): 1 iteració del bucle.
    // Un exercici de 3 sèries → 3 * 2 = 6 minuts.
    @Test
    void hauriaDeCalcularDuradaAmbUnExercici() {
        WorkoutSession session = new WorkoutSession(60);
        session.addExercise(new Exercise("Sentadilla", "Cames", 3, 12));

        assertEquals(6, session.getTotalDuration());
    }
    
    
    // Data driven + caixa negra: particions invàlides i valors frontera de maxDuration.
    // Rang vàlid: 15-180 minuts (mateix que UserProfile).
    //  -1 → partició invàlida (negatiu)
    //   0 → partició invàlida (zero)
    //  14 → valor frontera exterior inferior
    // 181 → valor frontera exterior superior
    @ParameterizedTest
    @ValueSource(ints = {-1, 0, 14, 181})
    void hauriaDeRebutjarDuradaMaximaFueraDeRang(int maxDuration) {
        assertThrows(IllegalArgumentException.class,
                () -> new WorkoutSession(maxDuration));
    }
    
    // Data driven + caixa negra: valors frontera vàlids de maxDuration (15 i 180).
    @ParameterizedTest
    @ValueSource(ints = {15, 180})
    void hauriaDePermetreDuradaMaximaAlsLimits(int maxDuration) {
        assertDoesNotThrow(() -> new WorkoutSession(maxDuration));
    }
    
    
    // Comprova que la llista d'exercicis retornada per la sessió no es pot modificar directament des de fora de la classe.
    @Test
    void hauriaDeRetornarLlistaNoModificable() {
        WorkoutSession session = new WorkoutSession(60);
        Exercise exercise = new Exercise("Sentadilla", "Cames", 3, 12);

        session.addExercise(exercise);

        assertThrows(UnsupportedOperationException.class,
                () -> session.getExercises().add(
                        new Exercise("Flexions", "Pit", 3, 10)));
    }
    
    // Mock object (Mockito) d'Exercise: controlem el nombre de sèries
    // per comprovar el càlcul de durada sense crear un exercici real.
    // 5 sèries * 2 min = 10 min.
    @Test
    void hauriaDeCalcularDuradaAmbExerciciMock() {
        WorkoutSession session = new WorkoutSession(20);
        Exercise exercise = mock(Exercise.class);
        when(exercise.getName()).thenReturn("Exercici mock");
        when(exercise.getSets()).thenReturn(5);

        session.addExercise(exercise);

        assertEquals(10, session.getTotalDuration());
    }

    // Mock object (Mockito): exercici amb 11 sèries (22 min) en una sessió de 20 min -> rebutjat.
    @Test
    void hauriaDeRebutjarExerciciMockQueSuperaLaDurada() {
        WorkoutSession session = new WorkoutSession(20);
        Exercise exercise = mock(Exercise.class);
        when(exercise.getName()).thenReturn("Exercici mock");
        when(exercise.getSets()).thenReturn(11);

        assertThrows(IllegalArgumentException.class, () -> session.addExercise(exercise));
    }
}