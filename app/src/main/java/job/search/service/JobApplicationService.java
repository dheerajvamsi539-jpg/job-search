package job.search.service;

import job.search.exception.DuplicateResourceException;
import job.search.exception.ResourceNotFoundException;
import job.search.model.*;
import job.search.repository.JobApplicationRepository;
import job.search.repository.JobRepository;
import job.search.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@SuppressWarnings("null")
public class JobApplicationService {

    private final JobApplicationRepository applicationRepository;
    private final UserProfileRepository profileRepository;
    private final JobRepository jobRepository;

    /**
     * Apply for a job — auto-fills application fields from the user's saved profile.
     */
    public JobApplication applyForJob(Long userProfileId, Long jobId, String coverLetter) {
        // Validate user profile exists
        UserProfile profile = profileRepository.findById(userProfileId)
                .orElseThrow(() -> new ResourceNotFoundException("User profile not found with id: " + userProfileId));

        // Validate job exists
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + jobId));

        // Check if job is active
        if (!job.getActive()) {
            throw new IllegalArgumentException("Cannot apply for an inactive job listing");
        }

        // Check for duplicate application
        if (applicationRepository.existsByUserProfileIdAndJobId(userProfileId, jobId)) {
            throw new DuplicateResourceException("You have already applied for this job");
        }

        // Build application with auto-filled fields from profile
        JobApplication application = JobApplication.builder()
                .status(ApplicationStatus.APPLIED)
                .appliedDate(LocalDateTime.now())
                .coverLetter(coverLetter)
                // ---- Auto-filled from profile ----
                .appliedName(profile.getFullName())
                .appliedEmail(profile.getEmail())
                .appliedPhone(profile.getPhone())
                .appliedAddress(profile.getAddress())
                .appliedCity(profile.getCity())
                .appliedState(profile.getState())
                .appliedZipCode(profile.getZipCode())
                .appliedCountry(profile.getCountry())
                .appliedResumeUrl(profile.getResumeUrl())
                .appliedLinkedinUrl(profile.getLinkedinUrl())
                .appliedSummary(profile.getSummary())
                .build();

        // Bi-directional sync & cascade save
        profile.addJobApplication(application);
        job.addJobApplication(application);

        // We don't necessarily need to save the application directly if profile/job are managed and have CascadeType.ALL
        // But to be sure and return the saved instance with ID, we can flush or save.
        // Let's try to just return it if it gets persisted by cascade.
        // Actually, returning the application without save might return it without ID until flush.
        return applicationRepository.save(application);
    }

    @Transactional(readOnly = true)
    public JobApplication getApplication(Long id) {
        return applicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job application not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<JobApplication> getApplicationsByUser(Long userProfileId) {
        return applicationRepository.findByUserProfileId(userProfileId);
    }

    @Transactional(readOnly = true)
    public List<JobApplication> getApplicationsByJob(Long jobId) {
        return applicationRepository.findByJobId(jobId);
    }

    @Transactional(readOnly = true)
    public List<JobApplication> getApplicationsByStatus(ApplicationStatus status) {
        return applicationRepository.findByStatus(status);
    }

    @Transactional(readOnly = true)
    public List<JobApplication> getAllApplications() {
        return applicationRepository.findAll();
    }

    public JobApplication updateApplicationStatus(Long applicationId, ApplicationStatus newStatus) {
        JobApplication application = getApplication(applicationId);

        // Validate status transitions
        validateStatusTransition(application.getStatus(), newStatus);

        application.setStatus(newStatus);
        return applicationRepository.save(application);
    }

    private void validateStatusTransition(ApplicationStatus current, ApplicationStatus next) {
        // Define valid transitions
        boolean valid = switch (current) {
            case APPLIED -> next == ApplicationStatus.UNDER_REVIEW
                         || next == ApplicationStatus.REJECTED
                         || next == ApplicationStatus.WITHDRAWN;
            case UNDER_REVIEW -> next == ApplicationStatus.INTERVIEWING
                              || next == ApplicationStatus.REJECTED
                              || next == ApplicationStatus.WITHDRAWN;
            case INTERVIEWING -> next == ApplicationStatus.OFFERED
                              || next == ApplicationStatus.REJECTED
                              || next == ApplicationStatus.WITHDRAWN;
            case OFFERED -> next == ApplicationStatus.ACCEPTED
                         || next == ApplicationStatus.REJECTED
                         || next == ApplicationStatus.WITHDRAWN;
            case ACCEPTED, REJECTED, WITHDRAWN -> false;
        };

        if (!valid) {
            throw new IllegalArgumentException(
                    "Invalid status transition from " + current + " to " + next);
        }
    }

    public void deleteApplication(Long id) {
        if (!applicationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Job application not found with id: " + id);
        }
        applicationRepository.deleteById(id);
    }
}
