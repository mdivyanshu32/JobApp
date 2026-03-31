package com.divyansh.JobApp;

import com.divyansh.JobApp.model.JobPost;
import com.divyansh.JobApp.service.JobService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class JobController {

    @Autowired
    private JobService service;


    // HOME PAGE
    @GetMapping({"/","/home"})
    public String home()
    {
        return "home";
    }


    // SHOW ADD JOB PAGE
    @GetMapping("/addjob")
    public String addjob(Model model)
    {

        model.addAttribute("jobPost", new JobPost());

        return "addjob";
    }


    // HANDLE FORM SUBMIT
    @PostMapping("/handleForm")
    public String handleForm(@ModelAttribute JobPost jobPost)
    {

        service.addJob(jobPost);

        return "success";
    }


    // VIEW ALL JOBS
    @GetMapping("/viewalljobs")
    public String viewJobs(Model model)
    {

        List<JobPost> jobs = service.getAllJobs();

        model.addAttribute("jobPosts", jobs);

        return "viewalljobs";
    }

}