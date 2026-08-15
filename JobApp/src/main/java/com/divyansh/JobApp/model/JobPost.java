package com.divyansh.JobApp.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Component
@Entity
@Table(name = "job_posts")
public class JobPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int postId;

    @Column(nullable = false)
    private String postProfile;

    @Column(length = 2000)
    private String postDesc;

    private int reqExperience;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "job_post_tech_stack", joinColumns = @JoinColumn(name = "job_post_id"))
    @Column(name = "tech_name")
    private List<String> postTechStack;
}
