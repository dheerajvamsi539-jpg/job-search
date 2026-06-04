package job.search.service;

import job.search.exception.ResourceNotFoundException;
import job.search.model.Job;
import job.search.model.JobType;
import job.search.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@SuppressWarnings("null")
public class JobService {

    private final JobRepository jobRepository;

    public Job createJob(Job job) {
        return jobRepository.save(job);
    }

    @Transactional(readOnly = true)
    public Job getJob(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public Page<Job> getAllJobs(Pageable pageable) {
        return jobRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Page<Job> getActiveJobs(Pageable pageable) {
        return jobRepository.findByActiveTrue(pageable);
    }

    @Transactional(readOnly = true)
    public List<Job> getActiveJobs() {
        return jobRepository.findByActiveTrue();
    }

    @Transactional(readOnly = true)
    public Page<Job> searchJobs(String keyword, String location, JobType jobType,
                                BigDecimal minSalary, BigDecimal maxSalary, Pageable pageable) {
        return jobRepository.searchJobs(keyword, location, jobType, minSalary, maxSalary, pageable);
    }

    public Job updateJob(Long id, Job updated) {
        Job existing = getJob(id);

        existing.setTitle(updated.getTitle());
        existing.setCompany(updated.getCompany());
        existing.setDescription(updated.getDescription());
        existing.setLocation(updated.getLocation());
        existing.setJobType(updated.getJobType());
        existing.setSalaryMin(updated.getSalaryMin());
        existing.setSalaryMax(updated.getSalaryMax());
        existing.setRequirements(updated.getRequirements());
        existing.setDeadline(updated.getDeadline());
        existing.setActive(updated.getActive());
        existing.setContactEmail(updated.getContactEmail());
        existing.setApplicationUrl(updated.getApplicationUrl());

        return jobRepository.save(existing);
    }

    public void deleteJob(Long id) {
        if (!jobRepository.existsById(id)) {
            throw new ResourceNotFoundException("Job not found with id: " + id);
        }
        jobRepository.deleteById(id);
    }
}
