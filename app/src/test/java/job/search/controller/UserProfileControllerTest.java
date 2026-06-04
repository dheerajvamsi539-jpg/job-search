package job.search.controller;

import job.search.model.Education;
import job.search.model.UserProfile;
import job.search.model.WorkExperience;
import job.search.service.UserProfileService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserProfileController.class)
class UserProfileControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserProfileService profileService;

    @Test
    void getUserProfile_ShouldReturnProfileWithDetails() throws Exception {
        UserProfile profile = UserProfile.builder()
                .id(1L)
                .firstName("Dheeraj")
                .lastName("Vamsi")
                .email("dheeraj@example.com")
                .skills(List.of("Java", "Spring"))
                .build();

        Education edu = Education.builder()
                .institution("Stanford")
                .degree("MS")
                .startDate(LocalDate.of(2021, 1, 1))
                .build();
        profile.addEducation(edu);

        WorkExperience exp = WorkExperience.builder()
                .company("Google")
                .title("Engineer")
                .startDate(LocalDate.of(2023, 1, 1))
                .build();
        profile.addWorkExperience(exp);

        when(profileService.getProfile(1L)).thenReturn(profile);

        mockMvc.perform(get("/api/profiles/1"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Dheeraj"))
                .andExpect(jsonPath("$.skills[0]").value("Java"))
                .andExpect(jsonPath("$.educations[0].institution").value("Stanford"))
                .andExpect(jsonPath("$.workExperiences[0].company").value("Google"));
    }
}
