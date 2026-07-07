package com.resumeanalyzer.controller;

import com.resumeanalyzer.model.Resume;
import com.resumeanalyzer.repository.ResumeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@CrossOrigin(origins = "*")
@RestController
public class ResumeController {

    @Autowired
    private ResumeRepository resumeRepository;

    @GetMapping("/")
    public String home() {
        return "AI Resume Analyzer Running Successfully!";
    }

    @PostMapping("/analyze")
    public Map<String, Object> analyze(@RequestBody Map<String, String> payload) {
        String resumeText = payload.get("resumeText");

        // Save resume into database
        Resume resume = new Resume();
        resume.setResumeText(resumeText);
        resumeRepository.save(resume);

        // Simple skill extraction
        List<String> skills = new ArrayList<>();
        if (resumeText.toLowerCase().contains("java")) skills.add("Java");
        if (resumeText.toLowerCase().contains("spring boot")) skills.add("Spring Boot");
        if (resumeText.toLowerCase().contains("mysql")) skills.add("MySQL");
        if (resumeText.toLowerCase().contains("rest")) skills.add("REST APIs");
        if (resumeText.toLowerCase().contains("hibernate")) skills.add("Hibernate");

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Resume saved successfully");
        response.put("skills", skills);

        return response;
    }
}

