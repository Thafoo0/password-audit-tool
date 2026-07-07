package com.froot;

import com.google.gson.Gson;

public class Main {
    public static void main(String[] args) {
        
        String fakeJson = """
            {
                "targetName": "John Smith",
                "estimatedEntropy": 45,
                "keywords": ["john", "smith", "max"],
                "dates": ["1990"],
                "patterns": ["jsmith1990"],
                "substitutions": {"a": "@", "i": "1"}
            }
            """;
        
        Gson gson = new Gson();
        
        try {
            PasswordRules rules = gson.fromJson(fakeJson, PasswordRules.class);
            
            if (rules.getKeywords() == null) {
                System.out.println("WARNING: LLM returned empty or invalid JSON");
            }
            
            System.out.println("Target Name: " + rules.getTargetName());
            System.out.println("Estimated Entropy: " + rules.getEstimatedEntropy());
            System.out.println("Keywords: " + rules.getKeywords());
            System.out.println("Dates: " + rules.getDates());
            System.out.println("Patterns: " + rules.getPatterns());
            System.out.println("Substitutions: " + rules.getSubstitutions());
            
            String jsonOutput = gson.toJson(rules);
            System.out.println("=== CONVERTED BACK TO JSON ===");
            System.out.println(jsonOutput);
            
        } catch (Exception e) {
            System.out.println("ERROR: Failed to parse LLM response");
            System.out.println("Reason: " + e.getMessage());
        }
    }
}