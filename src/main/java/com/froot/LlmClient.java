package com.froot;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class LlmClient {
    
    private final String apiUrl;
    private final HttpClient client;
    
    public LlmClient() throws Exception {
        String apiKey = ConfigLoader.getApiKey();
        this.apiUrl = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + apiKey;
        this.client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();
    }
    
    public String sendPrompt(String promptText) throws Exception {
        for (int i = 0; i < 3; i++) {
            try {
                return attemptSend(promptText);
            } catch (Exception e) {
                if (i == 2) throw e;
                System.out.println("Attempt " + (i + 1) + " failed, retrying in 2 seconds...");
                Thread.sleep(2000);
            }
        }
        throw new RuntimeException("Unreachable");
    }
    
    private String attemptSend(String promptText) throws Exception {
        
        String requestBody = """
            {
                "contents": [{
                    "parts": [{
                        "text": "%s"
                    }]
                }]
            }
            """.formatted(promptText.replace("\"", "\\\""));
        
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(apiUrl))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(requestBody))
            .build();
        
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        
        if (response.statusCode() != 200) {
            throw new RuntimeException("API Error: " + response.statusCode() + " - " + response.body());
        }
        
        return response.body();
    }
    
public PasswordRules analyzeText(String fileContent) throws Exception {
    
    String systemPrompt = """
        TASK: Analyze the provided personal information and extract password generation patterns.
        
        RULES:
        1. Extract ONLY facts from the text. Do not invent information.
        2. Identify: names, dates, hobbies, pets, companies, numbers, sports teams.
        3. Generate likely password patterns (e.g., "John1990", "MaxFootball7").
        4. Suggest common leet substitutions found in the text (e.g., if "password" appears, suggest {"a":"@","o":"0"}).
        
        OUTPUT FORMAT: Respond with ONLY a JSON object. No markdown code blocks. No explanations.
        "keywords", "dates", and "patterns" MUST be JSON arrays of strings, never objects.
        "substitutions" MUST be a JSON object of letter-to-symbol pairs.
        
        EXAMPLE of correct format:
        {"keywords": ["john", "smith"], "dates": ["1990"], "patterns": ["john1990"], "substitutions": {"a": "@"}}
        
        TEXT:
        """ + fileContent;
    
    for (int attempt = 0; attempt < 3; attempt++) {
        String rawResponse = sendPrompt(systemPrompt);
        
        JsonObject outer = JsonParser.parseString(rawResponse).getAsJsonObject();
        String innerJson = outer
            .getAsJsonArray("candidates")
            .get(0).getAsJsonObject()
            .getAsJsonObject("content")
            .getAsJsonArray("parts")
            .get(0).getAsJsonObject()
            .get("text").getAsString();
        
        try {
            Gson gson = new Gson();
            PasswordRules rules = gson.fromJson(innerJson, PasswordRules.class);
            return rules; // success, exit immediately
        } catch (Exception e) {
            System.out.println("AI returned bad JSON structure, retrying analysis (attempt " + (attempt + 1) + ")...");
        }
    }
    
    throw new RuntimeException("AI failed to return valid JSON after 3 attempts");
}
}