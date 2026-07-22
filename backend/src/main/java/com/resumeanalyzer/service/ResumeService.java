package com.resumeanalyzer.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ResumeService {

    private final List<String> requiredSkills = Arrays.asList(
            "java",
            "spring",
            "spring boot",
            "mysql",
            "sql",
            "html",
            "css",
            "javascript",
            "react",
            "git",
            "github",
            "rest api",
            "hibernate",
            "docker",
            "aws"
    );

    // Extract skills from resume
    public List<String> extractSkills(String resumeText) {

        List<String> foundSkills = new ArrayList<>();

        String text = resumeText.toLowerCase();

        for (String skill : requiredSkills) {
            if (text.contains(skill)) {
                foundSkills.add(skill);
            }
        }

        return foundSkills;
    }

    // Calculate ATS Score
    public int calculateATSScore(List<String> skillsFound) {

        int score = (skillsFound.size() * 100) / requiredSkills.size();

        if (score > 100) {
            score = 100;
        }

        return score;
    }

    // Missing Skills
    public List<String> getMissingSkills(List<String> foundSkills) {

        List<String> missing = new ArrayList<>();

        for (String skill : requiredSkills) {
            if (!foundSkills.contains(skill)) {
                missing.add(skill);
            }
        }

        return missing;
    }

    // Suggestions
    public List<String> getSuggestions(int score) {

        List<String> suggestions = new ArrayList<>();

        if (score < 50) {
            suggestions.add("Add more technical skills.");
            suggestions.add("Include 2-3 real-world projects.");
            suggestions.add("Add internships or certifications.");
            suggestions.add("Improve resume formatting.");
        } else if (score < 75) {
            suggestions.add("Add cloud technologies like AWS.");
            suggestions.add("Improve project descriptions.");
            suggestions.add("Include GitHub and LinkedIn profile links.");
        } else {
            suggestions.add("Excellent resume.");
            suggestions.add("Ready for most software developer roles.");
        }

        return suggestions;
    }

    // Job Match Percentage
    public int calculateJobMatch(List<String> skillsFound) {

        return (skillsFound.size() * 100) / requiredSkills.size();
    }

}