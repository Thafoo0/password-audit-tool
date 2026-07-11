package com.froot;

import java.util.*;

public class PasswordMutator {
    
    public static List<String> caseVariants(String word) {
        List<String> results = new ArrayList<>();
        results.add(word.toLowerCase());
        results.add(word.toUpperCase());
        results.add(word.substring(0,1).toUpperCase() + word.substring(1).toLowerCase());
        return results;
    }
    
    public static List<String> leetVariants(String word, Map<String, String> substitutions) {
        List<String> results = new ArrayList<>();
        results.add(word);
        
        String mutated = word;
        for (Map.Entry<String, String> entry : substitutions.entrySet()) {
            mutated = mutated.replace(entry.getKey(), entry.getValue());
        }
        results.add(mutated);
        return results;
    }
    
    public static List<String> addSuffixes(String word) {
        List<String> results = new ArrayList<>();
        String[] suffixes = {"", "123", "!", "1", "2024", "2025", "2026"};
        for (String s : suffixes) {
            results.add(word + s);
        }
        return results;
    }
}