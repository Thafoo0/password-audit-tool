package com.froot;

import java.util.*;

public class CombinatorialEngine {
    
    // Kept minimal per your request: no separator, @ or !
    private static final String[] SEPARATORS = {"", "@", "!"};
    
    public List<String> generateCombinations(List<String> keywords, List<String> dates) {
        Set<String> results = new LinkedHashSet<>(); // Set = no duplicate passwords
        
        for (String kw : keywords) {
            for (String date : dates) {
                for (String sep : SEPARATORS) {
                    results.add(kw + sep + date);
                    results.add(date + sep + kw);
                }
            }
        }
        
        // Raw dates alone - people often just use their birthday as a password
        results.addAll(dates);
        
        return new ArrayList<>(results);
    }
    
    public List<String> generateKeywordCombinations(List<String> keywords) {
        Set<String> results = new LinkedHashSet<>();
        
        for (String kw1 : keywords) {
            for (String kw2 : keywords) {
                for (String sep : SEPARATORS) {
                    results.add(kw1 + sep + kw2);
                }
            }
        }
        
        return new ArrayList<>(results);
    }
    
    public List<String> cleanKeywords(List<String> keywords) {
        Set<String> seen = new LinkedHashSet<>();
        for (String kw : keywords) {
            if (kw == null || kw.trim().isEmpty()) continue;
            seen.add(kw.replace(" ", "").toLowerCase());
        }
        return new ArrayList<>(seen);
    }
}