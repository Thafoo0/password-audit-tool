package com.froot;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class PasswordWriter {
    
    private final BufferedWriter writer;
    
    public PasswordWriter(String filename) throws IOException {
        this.writer = new BufferedWriter(new FileWriter(filename));
    }
    
    public synchronized void writePassword(String password) throws IOException {
        writer.write(password);
        writer.newLine();
    }
    
    public void close() throws IOException {
        writer.close();
    }
}