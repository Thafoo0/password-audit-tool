package com.froot;

import java.util.*;

public class CombinatorialEngine {
    
    public List<String> generateCombinations(List<String> keywords, List<String> dates) {
        List<String> results = new ArrayList<>();
        String[] separators = {"", "_", "-", ".", "!"};
        
        for (String kw : keywords) {
            for (String date : dates) {
                for (String sep : separators) {
                    results.add(kw + sep + date);
                    results.add(date + sep + kw);
                }
            }
        }
        return results;
    }
}