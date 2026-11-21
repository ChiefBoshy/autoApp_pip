
package com.autoapply.aa.controller;

import com.autoapply.aa.dto.jobApplication.*;
import com.autoapply.aa.service.JobApplicationService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/job-applications")
@RequiredArgsConstructor
public class JobApplicationController {

    private final JobApplicationService service;

    // POST: Registrar solicitud.
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JobApplicationResponse create(
            @RequestBody JobApplicationRequest request) {

        return service.create(request);
    }

    // GET: Consultar todas las solicitudes.
    @GetMapping
    public List<JobApplicationResponse> findAll() {

        return service.findAll();
    }
}
