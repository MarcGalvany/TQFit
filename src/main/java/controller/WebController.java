
package controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import model.Equipment;
import model.Goal;
import model.Level;
import view.WebWorkoutView;

@Controller
public class WebController {

    private final WorkoutController workoutController;
    private final WebWorkoutView webView;

    public WebController(
            WorkoutController workoutController,
            WebWorkoutView webView) {
        this.workoutController = workoutController;
        this.webView = webView;
    }

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @PostMapping("/generate")
    public String generate(
            @RequestParam int age,
            @RequestParam Level level,
            @RequestParam Goal goal,
            @RequestParam int trainingDays,
            @RequestParam int sessionDuration,
            @RequestParam Equipment equipment,
            Model model) {

        workoutController.generateRoutine(
                age, level, goal, trainingDays, sessionDuration, equipment);

        if (webView.getErrorMessage() != null) {
            model.addAttribute("error", webView.getErrorMessage());
            return "home";
        }

        model.addAttribute("plan", webView.getWorkoutPlan());
        return "result";
    }
}


