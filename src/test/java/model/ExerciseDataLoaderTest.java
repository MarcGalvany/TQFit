
package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

class ExerciseDataLoaderTest {

    @Test
    void hauriaDeCarregarEls83ExercicisDelExcel() {
        ExerciseDataLoader loader = new ExerciseDataLoader();

        ExerciseCatalog catalog = loader.loadCatalog();

        assertNotNull(catalog);
        assertEquals(83, catalog.getExercises().size());
    }
}
