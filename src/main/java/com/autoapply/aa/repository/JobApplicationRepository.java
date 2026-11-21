
package com.autoapply.aa.repository;

import com.autoapply.aa.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

// Hereda operaciones CRUD de Spring Data JPA.
public interface JobApplicationRepository
        extends JpaRepository<JobApplication, Long> {
}
