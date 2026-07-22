package com.resumeanalyzer.service;

import com.resumeanalyzer.dto.Content;
import com.resumeanalyzer.dto.GeminiRequest;
import com.resumeanalyzer.dto.Part;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate;

    public GeminiService() {
        this.restTemplate = new RestTemplate();
    }

    public String analyzeResume(String resumeText) {

        if (resumeText == null || resumeText.isBlank()) {
            return "Resume text is empty.";
        }

        String prompt = """
                You are an expert ATS Resume Analyzer.

                Analyze the following resume and provide:

                1. ATS Score (0-100)
                2. Technical Skills Found
                3. Missing Skills
                4. Resume Strengths
                5. Weaknesses
                6. Suggested Certifications
                7. Suggested Projects
                8. Resume Improvement Tips
                9. Overall Feedback

                Resume:
                """ + resumeText;

        Part part = new Part(prompt);
        Content content = new Content(List.of(part));
        GeminiRequest request = new GeminiRequest(List.of(content));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<GeminiRequest> entity =
                new HttpEntity<>(request, headers);

        String url =
                "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key="
                        + apiKey;

        try {

            ResponseEntity<String> response =
                    restTemplate.postForEntity(url, entity, String.class);

            return response.getBody();

        } catch (Exception e) {

            return "Gemini API Error: " + e.getMessage();
        }
    }
}