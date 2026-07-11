package com.froot;

import java.util.*;
import java.util.concurrent.*;

public class ParallelGenerator {
    
    private final ExecutorService executor;
    
    public ParallelGenerator() {
        this.executor = Executors.newFixedThreadPool(
            Runtime.getRuntime().availableProcessors()
        );
    }
    
    public void generateInParallel(List<String> baseWords, String outputFile) throws Exception {
        int chunkSize = baseWords.size() / 4;
        
        List<Future<?>> futures = new ArrayList<>();
        
        for (int i = 0; i < 4; i++) {
            int start = i * chunkSize;
            int end = (i == 3) ? baseWords.size() : (i + 1) * chunkSize;
            
            List<String> chunk = baseWords.subList(start, end);
            
            Future<?> f = executor.submit(() -> {
                for (String word : chunk) {
                    System.out.println(Thread.currentThread().getName() + " processing: " + word);
                }
            });
            futures.add(f);
        }
        
        for (Future<?> f : futures) {
            f.get();
        }
        
        executor.shutdown();
    }
}