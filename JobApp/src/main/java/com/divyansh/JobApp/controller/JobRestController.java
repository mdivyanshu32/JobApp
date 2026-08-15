package com.divyansh.JobApp.controller;

import com.divyansh.JobApp.model.JobPost;
import com.divyansh.JobApp.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "*")
public class JobRestController {

    @Autowired
    private JobService service;

    // GET ALL JOBS OR SEARCH BY KEYWORD
    @GetMapping
    public ResponseEntity<List<JobPost>> getAllJobs(@RequestParam(required = false) String keyword) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            return ResponseEntity.ok(service.searchJobs(keyword));
        }
        return ResponseEntity.ok(service.getAllJobs());
    }

    // GET SINGLE JOB BY ID
    @GetMapping("/{id}")
    public ResponseEntity<JobPost> getJobById(@PathVariable int id) {
        JobPost job = service.getJob(id);
        if (job != null && job.getPostId() != 0) {
            return ResponseEntity.ok(job);
        }
        return ResponseEntity.notFound().build();
    }

    // CREATE NEW JOB
    @PostMapping
    public ResponseEntity<JobPost> createJob(@RequestBody JobPost jobPost) {
        service.addJob(jobPost);
        return ResponseEntity.status(HttpStatus.CREATED).body(jobPost);
    }

    // UPDATE EXISTING JOB
    @PutMapping("/{id}")
    public ResponseEntity<JobPost> updateJob(@PathVariable int id, @RequestBody JobPost jobPost) {
        JobPost existingJob = service.getJob(id);
        if (existingJob == null || existingJob.getPostId() == 0) {
            return ResponseEntity.notFound().build();
        }
        jobPost.setPostId(id);
        service.updateJob(jobPost);
        return ResponseEntity.ok(jobPost);
    }

    // DELETE JOB
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJob(@PathVariable int id) {
        JobPost existingJob = service.getJob(id);
        if (existingJob == null || existingJob.getPostId() == 0) {
            return ResponseEntity.notFound().build();
        }
        service.deleteJob(id);
        return ResponseEntity.noContent().build();
    }
}
