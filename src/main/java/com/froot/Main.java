package com.froot;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            // Step 1: Read file
            String content = java.nio.file.Files.readString(
                java.nio.file.Path.of("wordlist.txt")
            );
            
            // Step 2: AI analysis
        LlmClient client = new LlmClient();
        PasswordRules rules = client.analyzeText(content);
            
        System.out.println("Keywords: " + rules.getKeywords());
        System.out.println("Dates: " + rules.getDates());
            
            // Step 3: Generate base combinations
        CombinatorialEngine engine = new CombinatorialEngine();

        List<String> cleanedKeywords = engine.cleanKeywords(rules.getKeywords());

        List<String> bases = engine.generateCombinations(
            cleanedKeywords,
            rules.getDates()
        );

            List<String> keywordCombos = engine.generateKeywordCombinations(cleanedKeywords);
            bases.addAll(keywordCombos);

            // Year combinations
            List<String> years = List.of("2003","2006","2020", "2021", "2022", "2023", "2024", "2025", "2026", "2027");
            List<String> yearCombos = engine.generateKeywordCombinations(years);
            bases.addAll(yearCombos);
            
            // Step 4 & 5: Mutate and write
            PasswordWriter writer = new PasswordWriter("result_wordlist.txt");
            int count = 0;
            
            long start = System.currentTimeMillis();
            
            for (String base : bases) {
                List<String> variants = PasswordMutator.caseVariants(base);
                for (String v : variants) {
                    List<String> leet = PasswordMutator.leetVariants(v, rules.getSubstitutions());
                    for (String l : leet) {
                        List<String> finalForms = PasswordMutator.addSuffixes(l);
                        for (String password : finalForms) {
                            writer.writePassword(password);
                            count++;
                        }
                    }
                }
            }
            
            writer.close();
            long end = System.currentTimeMillis();
            
            System.out.println("Generated " + count + " passwords in " + (end - start) + "ms");
            System.out.println("Done. Check result_wordlist.txt");
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}