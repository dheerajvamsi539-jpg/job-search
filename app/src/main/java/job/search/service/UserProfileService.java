package job.search.service;

import job.search.exception.DuplicateResourceException;
import job.search.exception.ResourceNotFoundException;
import job.search.model.Education;
import job.search.model.UserProfile;
import job.search.model.WorkExperience;
import job.search.repository.EducationRepository;
import job.search.repository.UserProfileRepository;
import job.search.repository.WorkExperienceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@SuppressWarnings("null")
public class UserProfileService {

    private final UserProfileRepository profileRepository;
    private final EducationRepository educationRepository;
    private final WorkExperienceRepository experienceRepository;

    public UserProfile createProfile(UserProfile profile) {
        if (profileRepository.existsByEmail(profile.getEmail())) {
            throw new DuplicateResourceException("A profile with email '" + profile.getEmail() + "' already exists");
        }
        return profileRepository.save(profile);
    }

    @Transactional(readOnly = true)
    public UserProfile getProfile(Long id) {
        return profileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User profile not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public UserProfile getProfileByEmail(String email) {
        return profileRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User profile not found with email: " + email));
    }

    @Transactional(readOnly = true)
    public List<UserProfile> getAllProfiles() {
        return profileRepository.findAll();
    }

    public UserProfile updateProfile(Long id, UserProfile updated) {
        UserProfile existing = getProfile(id);

        existing.setFirstName(updated.getFirstName());
        existing.setLastName(updated.getLastName());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        existing.setAddress(updated.getAddress());
        existing.setCity(updated.getCity());
        existing.setState(updated.getState());
        existing.setZipCode(updated.getZipCode());
        existing.setCountry(updated.getCountry());
        existing.setLinkedinUrl(updated.getLinkedinUrl());
        existing.setPortfolioUrl(updated.getPortfolioUrl());
        existing.setResumeUrl(updated.getResumeUrl());
        existing.setSummary(updated.getSummary());
        existing.setSkills(updated.getSkills());

        return profileRepository.save(existing);
    }

    public void deleteProfile(Long id) {
        if (!profileRepository.existsById(id)) {
            throw new ResourceNotFoundException("User profile not found with id: " + id);
        }
        profileRepository.deleteById(id);
    }

    // ---- Education ----

    public Education addEducation(Long profileId, Education education) {
        UserProfile profile = getProfile(profileId);
        education.setUserProfile(profile);
        return educationRepository.save(education);
    }

    @Transactional(readOnly = true)
    public List<Education> getEducations(Long profileId) {
        return educationRepository.findByUserProfileId(profileId);
    }

    public void deleteEducation(Long educationId) {
        if (!educationRepository.existsById(educationId)) {
            throw new ResourceNotFoundException("Education record not found with id: " + educationId);
        }
        educationRepository.deleteById(educationId);
    }

    // ---- Work Experience ----

    public WorkExperience addWorkExperience(Long profileId, WorkExperience experience) {
        UserProfile profile = getProfile(profileId);
        experience.setUserProfile(profile);
        return experienceRepository.save(experience);
    }

    @Transactional(readOnly = true)
    public List<WorkExperience> getWorkExperiences(Long profileId) {
        return experienceRepository.findByUserProfileId(profileId);
    }

    public void deleteWorkExperience(Long experienceId) {
        if (!experienceRepository.existsById(experienceId)) {
            throw new ResourceNotFoundException("Work experience record not found with id: " + experienceId);
        }
        experienceRepository.deleteById(experienceId);
    }
}
