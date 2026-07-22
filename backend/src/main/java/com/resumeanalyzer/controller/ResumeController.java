package com.resumeanalyzer.controller;

import com.resumeanalyzer.model.Resume;
import com.resumeanalyzer.repository.ResumeRepository;
import com.resumeanalyzer.service.GeminiService;
import com.resumeanalyzer.service.ResumeAnalyzerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/resume")
@CrossOrigin(origins="*")
public class ResumeController {

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private ResumeAnalyzerService resumeAnalyzerService;

    @Autowired
    private GeminiService geminiService;

    @PostMapping("/analyze")
    public Map<String,Object> analyzeResume(@RequestBody Map<String,String> request){

        String resumeText=request.get("resumeText");

        Resume resume=new Resume();

        resume.setResumeText(resumeText);

        Map<String,Object> result=
                resumeAnalyzerService.analyzeResume(resumeText);

        resume.setAtsScore((Integer)result.get("atsScore"));

        resume.setSkills(result.get("skillsFound").toString());

        resume.setMissingSkills(result.get("missingSkills").toString());

        resume.setSuggestions(result.get("suggestions").toString());

        resumeRepository.save(resume);

        return result;

    }

    @PostMapping("/match")
    public Map<String,Object> matchResume(@RequestBody Map<String,String> request){

        return resumeAnalyzerService.matchResume(

                request.get("resume"),

                request.get("jobDescription")

        );

    }

    @PostMapping("/gemini")
    public String gemini(@RequestBody Map<String,String> request){

        return geminiService.analyzeResume(

                request.get("resumeText")

        );

    }

}