package com.divyansh.JobApp.service;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class AIService {

    /**
     * AI Resume Matcher: Analyzes candidate resume text against job post requirements.
     */
    public Map<String, Object> analyzeResumeMatch(String jobProfile, String jobDesc, List<String> techStack, int reqExperience, String resumeText) {
        Map<String, Object> result = new LinkedHashMap<>();

        if (resumeText == null || resumeText.trim().isEmpty()) {
            result.put("matchScore", 0);
            result.put("matchingSkills", Collections.emptyList());
            result.put("missingSkills", techStack != null ? techStack : Collections.emptyList());
            result.put("advice", "Please paste your resume text to perform an AI skill match analysis.");
            return result;
        }

        String normalizedResume = resumeText.toLowerCase();
        List<String> matchedSkills = new ArrayList<>();
        List<String> missingSkills = new ArrayList<>();

        if (techStack != null) {
            for (String tech : techStack) {
                if (normalizedResume.contains(tech.toLowerCase())) {
                    matchedSkills.add(tech);
                } else {
                    missingSkills.add(tech);
                }
            }
        }

        // Calculate skill match ratio (weight: 60%)
        double skillScore = 0;
        if (techStack != null && !techStack.isEmpty()) {
            skillScore = ((double) matchedSkills.size() / techStack.size()) * 60.0;
        } else {
            skillScore = 60.0;
        }

        // Calculate keyword/context match ratio (weight: 25%)
        double textScore = 0;
        String[] descWords = jobDesc.toLowerCase().split("\\W+");
        long matchingDescWords = Arrays.stream(descWords)
                .filter(w -> w.length() > 4)
                .filter(normalizedResume::contains)
                .count();
        if (descWords.length > 0) {
            textScore = Math.min(25.0, (double) matchingDescWords / 15.0 * 25.0);
        }

        // Detect experience in resume (weight: 15%)
        double expScore = 15.0;
        Pattern expPattern = Pattern.compile("(\\d+)\\+?\\s*(years?|yrs?)", Pattern.CASE_INSENSITIVE);
        Matcher matcher = expPattern.matcher(resumeText);
        if (matcher.find()) {
            try {
                int detectedExp = Integer.parseInt(matcher.group(1));
                if (detectedExp < reqExperience) {
                    expScore = Math.max(5.0, 15.0 * ((double) detectedExp / reqExperience));
                }
            } catch (NumberFormatException ignored) {}
        }

        int totalScore = (int) Math.round(skillScore + textScore + expScore);
        totalScore = Math.min(98, Math.max(15, totalScore)); // Bound score between 15% and 98%

        String advice;
        if (totalScore >= 80) {
            advice = "🌟 Outstanding Match! Your profile closely matches the core requirements for " + jobProfile + ". Highlight your experience in " + String.join(", ", matchedSkills) + " during interviews.";
        } else if (totalScore >= 55) {
            advice = "👍 Good Compatibility. You match several key requirements, but adding experience with " + (missingSkills.isEmpty() ? "advanced patterns" : String.join(", ", missingSkills)) + " will significantly boost your application.";
        } else {
            advice = "💡 Skill Gap Identified. Consider acquiring hands-on practice with " + String.join(", ", missingSkills) + " to better align with this role's tech stack.";
        }

        result.put("matchScore", totalScore);
        result.put("matchingSkills", matchedSkills);
        result.put("missingSkills", missingSkills);
        result.put("advice", advice);

        return result;
    }

    /**
     * AI Job Description Generator: Generates job description from title & tech stack.
     */
    public String generateJobDescription(String profileTitle, int experience, List<String> techStack) {
        String techs = (techStack != null && !techStack.isEmpty()) ? String.join(", ", techStack) : "Modern Software Engineering Practices";
        
        return "We are looking for a highly skilled " + profileTitle + " with " + experience + "+ years of professional experience to join our core engineering team.\n\n" +
               "🚀 Core Responsibilities:\n" +
               "• Design, build, and maintain robust production services utilizing " + techs + ".\n" +
               "• Architect scalable cloud systems, participate in code reviews, and drive technical best practices.\n" +
               "• Collaborate closely with product managers, UX designers, and cross-functional engineering teams.\n" +
               "• Optimize application performance, resolve system bottlenecks, and implement continuous integration pipelines.\n\n" +
               "🎯 Qualifications & Key Skills:\n" +
               "• Proven expertise working with " + techs + ".\n" +
               "• " + experience + "+ years of software engineering experience delivering enterprise applications.\n" +
               "• Solid grasp of clean code principles, RESTful APIs, database design, and unit testing.\n" +
               "• Excellent problem-solving, communication, and team collaboration skills.";
    }

    /**
     * AI Technical Interview Question Generator.
     */
    public List<Map<String, String>> generateInterviewQuestions(String profileTitle, List<String> techStack, int experience) {
        List<Map<String, String>> questions = new ArrayList<>();
        List<String> techs = (techStack != null && !techStack.isEmpty()) ? techStack : List.of("Core Engineering", "System Design");

        int qIndex = 1;
        for (String tech : techs) {
            Map<String, String> q = new HashMap<>();
            q.put("id", String.valueOf(qIndex++));
            q.put("tech", tech);
            
            if (tech.equalsIgnoreCase("Java")) {
                q.put("question", "How does Garbage Collection work in modern JVMs, and what is the difference between G1, ZGC, and Parallel GC?");
                q.put("hint", "Focus on heap memory regions, pause times, concurrent mark-sweep cycles, and memory allocation tuning.");
            } else if (tech.equalsIgnoreCase("Spring Boot")) {
                q.put("question", "Explain the bean lifecycle in Spring Boot and how @Transactional propagation behaves across nested methods.");
                q.put("hint", "Mention BeanPostProcessor, @PostConstruct, AOP proxying, and REQUIRED vs REQUIRES_NEW propagation.");
            } else if (tech.equalsIgnoreCase("React")) {
                q.put("question", "What is the difference between useMemo, useCallback, and React.memo? When should you avoid over-optimizing?");
                q.put("hint", "Explain referential equality, re-rendering overhead, and cost of dependency array comparisons.");
            } else if (tech.equalsIgnoreCase("Python")) {
                q.put("question", "How does Python handle memory management with GIL (Global Interpreter Lock) and reference counting vs garbage collection?");
                q.put("hint", "Discuss CPython thread safety lock, cyclic garbage collector, and multiprocessing vs multithreading.");
            } else if (tech.equalsIgnoreCase("Docker") || tech.equalsIgnoreCase("Kubernetes")) {
                q.put("question", "How do Kubernetes Liveness, Readiness, and Startup probes differ in container orchestration?");
                q.put("hint", "Readiness determines traffic routing; Liveness triggers container restarts; Startup delays probes during init.");
            } else {
                q.put("question", "Explain best practices for optimizing performance and scalability when working with " + tech + ".");
                q.put("hint", "Focus on caching strategies, asynchronous processing, indexing, and resource management.");
            }
            questions.add(q);
        }

        return questions;
    }
}
