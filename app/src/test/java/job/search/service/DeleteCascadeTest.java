package job.search.service;

import job.search.model.*;
import job.search.repository.JobApplicationRepository;
import job.search.repository.JobRepository;
import job.search.repository.UserProfileRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class DeleteCascadeTest {

    @Autowired
    private JobService jobService;

    @Autowired
    private UserProfileService profileService;

    @Autowired
    private JobApplicationService applicationService;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private UserProfileRepository profileRepository;

    @Autowired
    private JobApplicationRepository applicationRepository;

    @Test
    void deletingJob_ShouldDeleteApplications() {
        // Create user
        UserProfile profile = UserProfile.builder()
                .firstName("Test")
                .lastName("User")
                .email("test@example.com")
                .build();
        profile = profileRepository.saveAndFlush(profile);

        // Create job
        Job job = Job.builder()
                .title("Test Job")
                .company("Test Co")
                .active(true)
                .build();
        job = jobRepository.saveAndFlush(job);

        // Create application
        JobApplication application = applicationService.applyForJob(profile.getId(), job.getId(), "Cover letter");
        Long applicationId = application.getId();

        assertThat(applicationRepository.existsById(applicationId)).isTrue();

        // Delete job
        jobService.deleteJob(job.getId());

        // Verify application is deleted
        assertThat(applicationRepository.existsById(applicationId)).isFalse();
    }

    @Test
    void deletingUser_ShouldDeleteApplications() {
        // Create user
        UserProfile profile = UserProfile.builder()
                .firstName("Test2")
                .lastName("User2")
                .email("test2@example.com")
                .build();
        profile = profileRepository.saveAndFlush(profile);

        // Create job
        Job job = Job.builder()
                .title("Test Job 2")
                .company("Test Co 2")
                .active(true)
                .build();
        job = jobRepository.saveAndFlush(job);

        // Create application
        JobApplication application = applicationService.applyForJob(profile.getId(), job.getId(), "Cover letter");
        Long applicationId = application.getId();

        assertThat(applicationRepository.existsById(applicationId)).isTrue();

        // Delete user
        profileService.deleteProfile(profile.getId());

        // Verify application is deleted
        assertThat(applicationRepository.existsById(applicationId)).isFalse();
    }
}
