
package model;

import java.io.InputStream;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExerciseDataLoader {

    public ExerciseCatalog loadCatalog() {
        ExerciseCatalog catalog = new ExerciseCatalog();

        try (InputStream input = getClass().getClassLoader()
                .getResourceAsStream("data/TQFit_Exercise_Catalog_Adapted.xlsx");
             Workbook workbook = new XSSFWorkbook(input)) {

            Sheet sheet = workbook.getSheetAt(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);

                if (row == null) {
                    continue;
                }

                String name = row.getCell(0).getStringCellValue();
                String muscleGroup = row.getCell(1).getStringCellValue();
                int sets = (int) row.getCell(2).getNumericCellValue();
                int repetitions = (int) row.getCell(3).getNumericCellValue();
                Level level = Level.valueOf(row.getCell(4).getStringCellValue());
                Equipment equipment = Equipment.valueOf(row.getCell(5).getStringCellValue());

                Exercise exercise = new Exercise(
                        name, muscleGroup, sets, repetitions, level, equipment);

                catalog.addExercise(exercise);
            }

        } catch (Exception e) {
            throw new IllegalStateException(
                    "No s'ha pogut carregar el catàleg d'exercicis", e);
        }

        return catalog;
    }
}
