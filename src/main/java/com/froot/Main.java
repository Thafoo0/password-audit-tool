package com.froot;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            // Test PasswordWriter first
            PasswordWriter writer = new PasswordWriter("test_output.txt");
            writer.writePassword("test1");
            writer.writePassword("test2");
            writer.writePassword("test3");
            writer.close();
            System.out.println("Check test_output.txt");
            
            // AI analysis (existing code)
            LlmClient client = new LlmClient();
            String content = java.nio.file.Files.readString(
                java.nio.file.Path.of("wordlist.txt")
            );
            PasswordRules rules = client.analyzeText(content);
            
            System.out.println("Keywords: " + rules.getKeywords());
            System.out.println("Dates: " + rules.getDates());
            System.out.println("Patterns: " + rules.getPatterns());
            System.out.println("Substitutions: " + rules.getSubstitutions());
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}