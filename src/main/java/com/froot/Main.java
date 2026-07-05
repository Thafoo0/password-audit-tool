package com.froot;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("ERROR: No file provided.");
            System.out.println("Usage: java -jar tool.jar <filename>");
            return;
        }
        String worldlist = args[0];
        try{
            String content = Files.readString(Path.of(worldlist));
            System.out.println("=== FILE CONTENT ===");
            System.out.println(content);
            System.out.println("=== END OF FILE ===");
        }
        catch (IOException e) {
            System.out.println("ERROR: Could not read file '" + worldlist + "'");
            System.out.println("Reason: " + e.getMessage());
        }
    }
}