package job.search.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "job_applications")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class JobApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_profile_id", nullable = false)
    @JsonBackReference("user-applications")
    private UserProfile userProfile;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_id", nullable = false)
    @JsonBackReference("job-applications")
    private Job job;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private ApplicationStatus status = ApplicationStatus.APPLIED;

    private LocalDateTime appliedDate;

    @Column(length = 3000)
    private String coverLetter;

    // ---- Auto-filled snapshot from UserProfile at time of application ----
    private String appliedName;
    private String appliedEmail;
    private String appliedPhone;
    private String appliedAddress;
    private String appliedCity;
    private String appliedState;
    private String appliedZipCode;
    private String appliedCountry;
    private String appliedResumeUrl;
    private String appliedLinkedinUrl;

    @Column(length = 2000)
    private String appliedSummary;

    @PrePersist
    public void prePersist() {
        if (appliedDate == null) {
            appliedDate = LocalDateTime.now();
        }
    }
}
