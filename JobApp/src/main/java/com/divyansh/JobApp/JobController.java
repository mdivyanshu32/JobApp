package com.divyansh.JobApp;

import com.divyansh.JobApp.model.JobPost;
import com.divyansh.JobApp.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class JobController {

    @Autowired
    private JobService service;

    // HOME PAGE
    @GetMapping({"/", "/home"})
    public String home(Model model) {
        List<JobPost> allJobs = service.getAllJobs();
        model.addAttribute("totalJobs", allJobs.size());
        model.addAttribute("featuredJobs", allJobs.stream().limit(3).toList());
        return "home";
    }

    // VIEW ALL JOBS WITH OPTIONAL SEARCH
    @GetMapping("/viewalljobs")
    public String viewJobs(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        List<JobPost> jobs = service.searchJobs(keyword);
        model.addAttribute("jobPosts", jobs);
        model.addAttribute("keyword", keyword);
        return "viewalljobs";
    }

    // SINGLE JOB DETAILS VIEW
    @GetMapping("/job/{id}")
    public String viewJobDetails(@PathVariable("id") int id, Model model) {
        JobPost job = service.getJob(id);
        if (job == null || job.getPostId() == 0) {
            return "redirect:/viewalljobs";
        }
        model.addAttribute("jobPost", job);
        return "jobdetails";
    }

    // SHOW ADD JOB PAGE
    @GetMapping("/addjob")
    public String addjob(Model model) {
        model.addAttribute("jobPost", new JobPost());
        return "addjob";
    }

    // HANDLE FORM SUBMIT FOR CREATING A JOB
    @PostMapping("/handleForm")
    public String handleForm(@ModelAttribute JobPost jobPost, Model model, RedirectAttributes redirectAttributes) {
        service.addJob(jobPost);
        model.addAttribute("jobPost", jobPost);
        redirectAttributes.addFlashAttribute("message", "Job post created successfully!");
        return "success";
    }

    // SHOW EDIT JOB PAGE
    @GetMapping("/editjob/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        JobPost job = service.getJob(id);
        if (job == null || job.getPostId() == 0) {
            return "redirect:/viewalljobs";
        }
        model.addAttribute("jobPost", job);
        return "editjob";
    }

    // HANDLE UPDATE JOB SUBMIT
    @PostMapping("/updatejob/{id}")
    public String updateJob(@PathVariable("id") int id, @ModelAttribute JobPost jobPost, RedirectAttributes redirectAttributes) {
        jobPost.setPostId(id);
        service.updateJob(jobPost);
        redirectAttributes.addFlashAttribute("message", "Job post updated successfully!");
        return "redirect:/job/" + id;
    }

    // HANDLE DELETE JOB
    @PostMapping("/deletejob/{id}")
    public String deleteJob(@PathVariable("id") int id, RedirectAttributes redirectAttributes) {
        service.deleteJob(id);
        redirectAttributes.addFlashAttribute("message", "Job post deleted successfully!");
        return "redirect:/viewalljobs";
    }
}