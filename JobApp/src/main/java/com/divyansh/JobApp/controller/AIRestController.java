package com.divyansh.JobApp.controller;

import com.divyansh.JobApp.model.JobPost;
import com.divyansh.JobApp.service.AIService;
import com.divyansh.JobApp.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "*")
public class AIRestController {

    @Autowired
    private AIService aiService;

    @Autowired
    private JobService jobService;

    // AI RESUME MATCHER ENDPOINT
    @PostMapping("/match")
    public ResponseEntity<Map<String, Object>> matchResume(@RequestBody Map<String, Object> request) {
        int jobId = request.containsKey("jobId") ? Integer.parseInt(request.get("jobId").toString()) : 0;
        String resumeText = request.containsKey("resumeText") ? request.get("resumeText").toString() : "";

        JobPost job = jobService.getJob(jobId);
        if (job == null || job.getPostId() == 0) {
            return ResponseEntity.notFound().build();
        }

        Map<String, Object> matchResult = aiService.analyzeResumeMatch(
            job.getPostProfile(),
            job.getPostDesc(),
            job.getPostTechStack(),
            job.getReqExperience(),
            resumeText
        );

        return ResponseEntity.ok(matchResult);
    }

    // AI JOB DESCRIPTION GENERATOR ENDPOINT
    @PostMapping("/generate-desc")
    public ResponseEntity<Map<String, String>> generateDesc(@RequestBody Map<String, Object> request) {
        String profile = request.getOrDefault("postProfile", "Software Engineer").toString();
        int exp = request.containsKey("reqExperience") ? Integer.parseInt(request.get("reqExperience").toString()) : 2;
        
        @SuppressWarnings("unchecked")
        List<String> techStack = (List<String>) request.get("postTechStack");

        String generatedText = aiService.generateJobDescription(profile, exp, techStack);
        return ResponseEntity.ok(Map.of("generatedDescription", generatedText));
    }

    // AI INTERVIEW QUESTIONS ENDPOINT
    @GetMapping("/interview-questions/{jobId}")
    public ResponseEntity<List<Map<String, String>>> getInterviewQuestions(@PathVariable int jobId) {
        JobPost job = jobService.getJob(jobId);
        if (job == null || job.getPostId() == 0) {
            return ResponseEntity.notFound().build();
        }

        List<Map<String, String>> questions = aiService.generateInterviewQuestions(
            job.getPostProfile(),
            job.getPostTechStack(),
            job.getReqExperience()
        );

        return ResponseEntity.ok(questions);
    }
}
