package com.froot;

public class Main {
    public static void main(String[] args) {
        try {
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