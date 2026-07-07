package com.froot;

import java.util.List;
import java.util.Map;

public class PasswordRules {
    private List<String> keywords;
    private List<String> dates;
    private List<String> patterns;
    private Map<String, String> substitutions;
    private String targetName;
    private int estimatedEntropy;
    
    public PasswordRules() {}
    
    public List<String> getKeywords() { return keywords; }
    public List<String> getDates() { return dates; }
    public List<String> getPatterns() { return patterns; }
    public Map<String, String> getSubstitutions() { return substitutions; }
    public String getTargetName() { return targetName; }
    public int getEstimatedEntropy() { return estimatedEntropy; }
}