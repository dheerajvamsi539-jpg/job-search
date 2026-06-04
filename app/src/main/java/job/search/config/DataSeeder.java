package job.search.config;

import job.search.model.*;
import job.search.repository.JobRepository;
import job.search.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
@SuppressWarnings("null")
public class DataSeeder implements CommandLineRunner {

    private final UserProfileRepository profileRepository;
    private final JobRepository jobRepository;

    @Override
    public void run(String... args) {
        seedUserProfiles();
        seedJobs();
        log.info("✅ Sample data seeded successfully!");
    }

    private void seedUserProfiles() {
        if (profileRepository.count() > 0) return;

        // Profile 1
        UserProfile profile1 = UserProfile.builder()
                .firstName("Dheeraj")
                .lastName("Vamsi")
                .email("dheeraj.vamsi@example.com")
                .phone("+1-555-0101")
                .address("123 Main Street")
                .city("San Francisco")
                .state("California")
                .zipCode("94105")
                .country("USA")
                .linkedinUrl("https://linkedin.com/in/dheerajvamsi")
                .portfolioUrl("https://dheerajvamsi.dev")
                .resumeUrl("https://dheerajvamsi.dev/resume.pdf")
                .summary("Full-stack developer with 3+ years of experience in Java, Spring Boot, React, and cloud technologies. Passionate about building scalable applications.")
                .skills(List.of("Java", "Spring Boot", "React", "Python", "AWS", "Docker", "PostgreSQL", "Git"))
                .build();

        Education edu1 = Education.builder()
                .institution("Stanford University")
                .degree("Master of Science")
                .fieldOfStudy("Computer Science")
                .startDate(LocalDate.of(2021, 8, 1))
                .endDate(LocalDate.of(2023, 6, 15))
                .gpa(3.9)
                .build();
        profile1.addEducation(edu1);

        Education edu2 = Education.builder()
                .institution("University of California, Berkeley")
                .degree("Bachelor of Science")
                .fieldOfStudy("Software Engineering")
                .startDate(LocalDate.of(2017, 8, 1))
                .endDate(LocalDate.of(2021, 5, 20))
                .gpa(3.7)
                .build();
        profile1.addEducation(edu2);

        WorkExperience exp1 = WorkExperience.builder()
                .company("Google")
                .title("Software Engineer")
                .location("Mountain View, CA")
                .startDate(LocalDate.of(2023, 7, 1))
                .currentJob(true)
                .description("Building scalable microservices for Google Cloud Platform. Working with Java, Kubernetes, and distributed systems.")
                .build();
        profile1.addWorkExperience(exp1);

        WorkExperience exp2 = WorkExperience.builder()
                .company("Meta")
                .title("Software Engineering Intern")
                .location("Menlo Park, CA")
                .startDate(LocalDate.of(2022, 6, 1))
                .endDate(LocalDate.of(2022, 9, 1))
                .currentJob(false)
                .description("Developed internal tools for content moderation using React and Python.")
                .build();
        profile1.addWorkExperience(exp2);

        profileRepository.save(profile1);

        // Profile 2
        UserProfile profile2 = UserProfile.builder()
                .firstName("Jane")
                .lastName("Smith")
                .email("jane.smith@example.com")
                .phone("+1-555-0202")
                .address("456 Oak Avenue")
                .city("New York")
                .state("New York")
                .zipCode("10001")
                .country("USA")
                .linkedinUrl("https://linkedin.com/in/janesmith")
                .resumeUrl("https://janesmith.com/resume.pdf")
                .summary("Data scientist with expertise in machine learning, deep learning, and statistical analysis. Experienced in NLP and computer vision.")
                .skills(List.of("Python", "TensorFlow", "PyTorch", "SQL", "R", "Tableau", "AWS SageMaker"))
                .build();

        Education edu3 = Education.builder()
                .institution("MIT")
                .degree("Master of Science")
                .fieldOfStudy("Data Science")
                .startDate(LocalDate.of(2020, 9, 1))
                .endDate(LocalDate.of(2022, 6, 15))
                .gpa(3.95)
                .build();
        profile2.addEducation(edu3);

        profileRepository.save(profile2);

        log.info("Seeded {} user profiles", profileRepository.count());
    }

    private void seedJobs() {
        if (jobRepository.count() > 0) return;

        List<Job> jobs = List.of(
                Job.builder()
                        .title("Senior Software Engineer")
                        .company("Google")
                        .description("Join our Cloud team to build next-generation infrastructure services. You'll design and implement scalable distributed systems serving millions of users.")
                        .location("Mountain View, CA")
                        .jobType(JobType.FULL_TIME)
                        .salaryMin(new BigDecimal("180000"))
                        .salaryMax(new BigDecimal("280000"))
                        .requirements(List.of("5+ years Java/Go experience", "Distributed systems knowledge", "BS/MS in Computer Science"))
                        .postedDate(LocalDate.now().minusDays(5))
                        .deadline(LocalDate.now().plusDays(30))
                        .contactEmail("jobs@google.com")
                        .active(true)
                        .build(),

                Job.builder()
                        .title("Frontend Developer")
                        .company("Meta")
                        .description("Build beautiful, performant user interfaces for our suite of social media products. Work with React, GraphQL, and cutting-edge web technologies.")
                        .location("Menlo Park, CA")
                        .jobType(JobType.FULL_TIME)
                        .salaryMin(new BigDecimal("150000"))
                        .salaryMax(new BigDecimal("230000"))
                        .requirements(List.of("3+ years React experience", "TypeScript proficiency", "CSS/HTML expertise"))
                        .postedDate(LocalDate.now().minusDays(3))
                        .deadline(LocalDate.now().plusDays(45))
                        .contactEmail("careers@meta.com")
                        .active(true)
                        .build(),

                Job.builder()
                        .title("Data Scientist")
                        .company("Netflix")
                        .description("Apply machine learning to improve content recommendation and user experience for 200M+ subscribers worldwide.")
                        .location("Los Gatos, CA")
                        .jobType(JobType.FULL_TIME)
                        .salaryMin(new BigDecimal("170000"))
                        .salaryMax(new BigDecimal("260000"))
                        .requirements(List.of("PhD or MS in CS/Statistics", "Python & ML frameworks", "Recommendation systems experience"))
                        .postedDate(LocalDate.now().minusDays(7))
                        .deadline(LocalDate.now().plusDays(20))
                        .contactEmail("datajobs@netflix.com")
                        .active(true)
                        .build(),

                Job.builder()
                        .title("DevOps Engineer")
                        .company("Amazon")
                        .description("Design and maintain CI/CD pipelines, infrastructure as code, and monitoring systems for AWS services.")
                        .location("Seattle, WA")
                        .jobType(JobType.FULL_TIME)
                        .salaryMin(new BigDecimal("140000"))
                        .salaryMax(new BigDecimal("220000"))
                        .requirements(List.of("AWS certified", "Terraform/CloudFormation", "Docker & Kubernetes", "Python/Bash scripting"))
                        .postedDate(LocalDate.now().minusDays(2))
                        .deadline(LocalDate.now().plusDays(60))
                        .contactEmail("devops-hiring@amazon.com")
                        .active(true)
                        .build(),

                Job.builder()
                        .title("Backend Engineer Intern")
                        .company("Stripe")
                        .description("Summer internship building payment infrastructure APIs. Work with Ruby, Java, and distributed databases.")
                        .location("San Francisco, CA")
                        .jobType(JobType.INTERNSHIP)
                        .salaryMin(new BigDecimal("8000"))
                        .salaryMax(new BigDecimal("10000"))
                        .requirements(List.of("Currently enrolled in CS program", "Java or Ruby experience", "API design knowledge"))
                        .postedDate(LocalDate.now().minusDays(10))
                        .deadline(LocalDate.now().plusDays(15))
                        .contactEmail("interns@stripe.com")
                        .active(true)
                        .build(),

                Job.builder()
                        .title("Mobile Developer")
                        .company("Apple")
                        .description("Build next-generation iOS features using Swift and SwiftUI. Work closely with design and product teams.")
                        .location("Cupertino, CA")
                        .jobType(JobType.FULL_TIME)
                        .salaryMin(new BigDecimal("160000"))
                        .salaryMax(new BigDecimal("250000"))
                        .requirements(List.of("4+ years iOS development", "Swift proficiency", "UIKit and SwiftUI"))
                        .postedDate(LocalDate.now().minusDays(1))
                        .deadline(LocalDate.now().plusDays(40))
                        .contactEmail("ios-jobs@apple.com")
                        .active(true)
                        .build(),

                Job.builder()
                        .title("Remote Full-Stack Developer")
                        .company("Shopify")
                        .description("Build e-commerce features end-to-end. Work with React, Node.js, Ruby on Rails, and GraphQL in a fully remote environment.")
                        .location("Remote")
                        .jobType(JobType.REMOTE)
                        .salaryMin(new BigDecimal("120000"))
                        .salaryMax(new BigDecimal("190000"))
                        .requirements(List.of("3+ years full-stack experience", "React + Node.js", "E-commerce domain knowledge a plus"))
                        .postedDate(LocalDate.now())
                        .deadline(LocalDate.now().plusDays(30))
                        .contactEmail("remote-hiring@shopify.com")
                        .active(true)
                        .build(),

                Job.builder()
                        .title("Freelance UI/UX Designer")
                        .company("Figma")
                        .description("Contract role designing enterprise collaboration features. Produce wireframes, prototypes, and final designs.")
                        .location("Remote")
                        .jobType(JobType.FREELANCE)
                        .salaryMin(new BigDecimal("80"))
                        .salaryMax(new BigDecimal("120"))
                        .requirements(List.of("Figma expertise", "Portfolio required", "Enterprise SaaS experience"))
                        .postedDate(LocalDate.now().minusDays(4))
                        .deadline(LocalDate.now().plusDays(14))
                        .contactEmail("design@figma.com")
                        .active(true)
                        .build()
        );

        jobRepository.saveAll(jobs);
        log.info("Seeded {} jobs", jobRepository.count());
    }
}
