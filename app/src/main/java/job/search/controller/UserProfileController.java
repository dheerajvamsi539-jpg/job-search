package job.search.controller;

import job.search.model.Education;
import job.search.model.UserProfile;
import job.search.model.WorkExperience;
import job.search.service.UserProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profiles")
@RequiredArgsConstructor
public class UserProfileController {

    private final UserProfileService profileService;

    @PostMapping
    public ResponseEntity<UserProfile> createProfile(@Valid @RequestBody UserProfile profile) {
        return ResponseEntity.status(HttpStatus.CREATED).body(profileService.createProfile(profile));
    }

    @GetMapping
    public ResponseEntity<List<UserProfile>> getAllProfiles() {
        return ResponseEntity.ok(profileService.getAllProfiles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserProfile> getProfile(@PathVariable Long id) {
        return ResponseEntity.ok(profileService.getProfile(id));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<UserProfile> getProfileByEmail(@PathVariable String email) {
        return ResponseEntity.ok(profileService.getProfileByEmail(email));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserProfile> updateProfile(@PathVariable Long id,
                                                     @Valid @RequestBody UserProfile profile) {
        return ResponseEntity.ok(profileService.updateProfile(id, profile));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProfile(@PathVariable Long id) {
        profileService.deleteProfile(id);
        return ResponseEntity.noContent().build();
    }

    // ---- Education ----

    @PostMapping("/{profileId}/education")
    public ResponseEntity<Education> addEducation(@PathVariable Long profileId,
                                                  @Valid @RequestBody Education education) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(profileService.addEducation(profileId, education));
    }

    @GetMapping("/{profileId}/education")
    public ResponseEntity<List<Education>> getEducations(@PathVariable Long profileId) {
        return ResponseEntity.ok(profileService.getEducations(profileId));
    }

    @DeleteMapping("/education/{educationId}")
    public ResponseEntity<Void> deleteEducation(@PathVariable Long educationId) {
        profileService.deleteEducation(educationId);
        return ResponseEntity.noContent().build();
    }

    // ---- Work Experience ----

    @PostMapping("/{profileId}/experience")
    public ResponseEntity<WorkExperience> addWorkExperience(@PathVariable Long profileId,
                                                            @Valid @RequestBody WorkExperience experience) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(profileService.addWorkExperience(profileId, experience));
    }

    @GetMapping("/{profileId}/experience")
    public ResponseEntity<List<WorkExperience>> getWorkExperiences(@PathVariable Long profileId) {
        return ResponseEntity.ok(profileService.getWorkExperiences(profileId));
    }

    @DeleteMapping("/experience/{experienceId}")
    public ResponseEntity<Void> deleteWorkExperience(@PathVariable Long experienceId) {
        profileService.deleteWorkExperience(experienceId);
        return ResponseEntity.noContent().build();
    }
}
