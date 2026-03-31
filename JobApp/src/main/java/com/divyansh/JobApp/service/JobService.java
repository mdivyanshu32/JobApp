package com.divyansh.JobApp.service;

import com.divyansh.JobApp.model.JobPost;
import com.divyansh.JobApp.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class JobService {

    @Autowired
    public JobRepo repo;

    public void addJob(JobPost jobPost) {
        repo.addJob(jobPost);
    }

    public List<JobPost> getAllJobs() {
        return repo.getAllJobs();

    }
}
