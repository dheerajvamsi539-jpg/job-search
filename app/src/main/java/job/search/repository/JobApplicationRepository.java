package job.search.repository;

import job.search.model.ApplicationStatus;
import job.search.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByUserProfileId(Long userProfileId);

    List<JobApplication> findByJobId(Long jobId);

    List<JobApplication> findByStatus(ApplicationStatus status);

    boolean existsByUserProfileIdAndJobId(Long userProfileId, Long jobId);
}
