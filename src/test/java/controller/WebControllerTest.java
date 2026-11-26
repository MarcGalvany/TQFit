package controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;

import com.tqfit.TqfitApplication;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.mockito.Mockito.verify;

import org.springframework.test.context.bean.override.mockito.MockitoBean;

import controller.WorkoutController;
import model.Equipment;
import model.Goal;
import model.Level;

import org.springframework.context.annotation.Import;
import com.tqfit.WorkoutConfig;

@WebMvcTest(controllers = WebController.class)
@ContextConfiguration(classes = TqfitApplication.class)
@Import(WorkoutConfig.class)
class WebControllerTest {

    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private WorkoutController workoutController;

    @Test
    void hauriaDeMostrarLaPaginaInicial() throws Exception {
        mockMvc.perform(get("/"))
            .andExpect(status().isOk())
            .andExpect(view().name("home"));
    }
    
    @Test
    void hauriaDeProcessarElFormulariDeGeneracio() throws Exception {
        mockMvc.perform(post("/generate")
                .param("age", "22")
                .param("level", "INTERMEDIATE")
                .param("goal", "HYPERTROPHY")
                .param("trainingDays", "4")
                .param("sessionDuration", "60")
                .param("equipment", "GYM"))
            .andExpect(status().isOk())
            .andExpect(view().name("result"));

        verify(workoutController).generateRoutine(
            22, Level.INTERMEDIATE, Goal.HYPERTROPHY,
            4, 60, Equipment.GYM
        );
    }
}
