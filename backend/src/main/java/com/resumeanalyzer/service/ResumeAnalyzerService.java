package com.resumeanalyzer.service;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ResumeAnalyzerService {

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
            "hibernate",
            "rest api",
            "git",
            "github",
            "docker",
            "aws"
    );

    public Map<String, Object> analyzeResume(String resumeText) {

        String text = resumeText.toLowerCase();

        List<String> skillsFound = new ArrayList<>();
        List<String> missingSkills = new ArrayList<>();
        List<String> suggestions = new ArrayList<>();

        for (String skill : requiredSkills) {
            if (text.contains(skill.toLowerCase())) {
                skillsFound.add(skill);
            } else {
                missingSkills.add(skill);
            }
        }

        int atsScore = (skillsFound.size() * 100) / requiredSkills.size();

        String level;

        if (atsScore >= 90) {
            level = "Excellent";
            suggestions.add("Excellent Resume.");
            suggestions.add("Ready for Software Developer roles.");
        } else if (atsScore >= 75) {
            level = "Good";
            suggestions.add("Add cloud technologies like AWS.");
            suggestions.add("Improve project descriptions.");
            suggestions.add("Add certifications.");
        } else if (atsScore >= 50) {
            level = "Average";
            suggestions.add("Add more technical skills.");
            suggestions.add("Include internships.");
            suggestions.add("Improve resume summary.");
            suggestions.add("Add GitHub project links.");
        } else {
            level = "Needs Improvement";
            suggestions.add("Improve resume formatting.");
            suggestions.add("Add multiple projects.");
            suggestions.add("Include certifications.");
            suggestions.add("Add technical skills.");
            suggestions.add("Practice DSA and mention it.");
        }

        Map<String, Object> result = new HashMap<>();
        result.put("atsScore", atsScore);
        result.put("resumeLevel", level);
        result.put("skillsFound", skillsFound);
        result.put("missingSkills", missingSkills);
        result.put("suggestions", suggestions);

        return result;
    }

    public Map<String, Object> matchResume(String resume, String jobDescription) {

        String resumeText = resume.toLowerCase();
        String jdText = jobDescription.toLowerCase();

        List<String> matchedSkills = new ArrayList<>();
        List<String> missingSkills = new ArrayList<>();

        int matched = 0;

        for (String skill : requiredSkills) {

            if (jdText.contains(skill)) {

                if (resumeText.contains(skill)) {
                    matchedSkills.add(skill);
                    matched++;
                } else {
                    missingSkills.add(skill);
                }
            }
        }

        int jobMatch = 0;

        if (matchedSkills.size() + missingSkills.size() > 0) {
            jobMatch = (matched * 100) /
                    (matchedSkills.size() + missingSkills.size());
        }

        Map<String, Object> map = new HashMap<>();
        map.put("jobMatch", jobMatch);
        map.put("matchedSkills", matchedSkills);
        map.put("missingSkills", missingSkills);

        return map;
    }
}