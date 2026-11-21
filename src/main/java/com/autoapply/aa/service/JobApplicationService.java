
package com.autoapply.aa.service;


import com.autoapply.aa.dto.jobApplication.*;
import com.autoapply.aa.entity.JobApplication;
import com.autoapply.aa.repository.JobApplicationRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobApplicationService {

    private final JobApplicationRepository repository;

    // Registrar una solicitud.
    public JobApplicationResponse create(JobApplicationRequest request) {

        JobApplication application = new JobApplication();

        application.setCompany(request.getCompany());
        application.setPosition(request.getPosition());

        // Valor predeterminado.
        application.setStatus(
            request.getStatus() != null
                ? request.getStatus()
                : "PENDING"
        );

        JobApplication saved = repository.save(application);

        return mapToResponse(saved);
    }

    // Consultar todas las solicitudes.
    public List<JobApplicationResponse> findAll() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Convertir Entity a DTO.
    private JobApplicationResponse mapToResponse(
            JobApplication application) {

        return new JobApplicationResponse(
                application.getId(),
                application.getCompany(),
                application.getPosition(),
                application.getStatus(),
                application.getApplicationDate(),
                application.getCreatedAt()
        );
    }
}
