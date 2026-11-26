
package com.tqfit;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.annotation.RequestScope;

import controller.WorkoutController;
import model.ExerciseCatalog;
import model.ExerciseDataLoader;
import model.WorkoutGenerator;
import view.WebWorkoutView;

@Configuration
public class WorkoutConfig {

    @Bean
    public ExerciseCatalog exerciseCatalog() {
        ExerciseDataLoader loader = new ExerciseDataLoader();
        return loader.loadCatalog();
    }

    @Bean
    public WorkoutGenerator workoutGenerator(ExerciseCatalog catalog) {
        return new WorkoutGenerator(catalog);
    }

    @Bean
    @RequestScope
    public WebWorkoutView webWorkoutView() {
        return new WebWorkoutView();
    }

    @Bean
    public WorkoutController workoutController(
            WorkoutGenerator generator, WebWorkoutView view) {
        return new WorkoutController(generator, view);
    }
}
