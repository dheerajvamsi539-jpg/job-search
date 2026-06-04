package job.search.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonBackReference;

import java.time.LocalDate;

@Entity
@Table(name = "work_experiences")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class WorkExperience {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Company name is required")
    @Column(nullable = false)
    private String company;

    @NotBlank(message = "Job title is required")
    @Column(nullable = false)
    private String title;

    private String location;
    private LocalDate startDate;
    private LocalDate endDate;

    @Builder.Default
    private Boolean currentJob = false;

    @Column(length = 2000)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_profile_id", nullable = false)
    @JsonBackReference("profile-experience")
    private UserProfile userProfile;
}
