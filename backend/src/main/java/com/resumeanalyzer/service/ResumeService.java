package com.resumeanalyzer.service;

import org.springframework.stereotype.Service;

@Service
public class ResumeService {

    public String analyzeSkills(String skills) {

        if(skills.toLowerCase().contains("java")) {
            return "Good Java Skills Found";
        }

        return "Need More Skills";
    }
}