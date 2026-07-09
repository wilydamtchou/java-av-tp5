package com.m2i.core;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

public class OutputReaderThread extends Thread {
    private final InputStream inputStream;
    private final StringBuilder output;

    public OutputReaderThread(InputStream inputStream, StringBuilder output) {
        this.inputStream = inputStream;
        this.output = output;
    }

    @Override
    public void run() {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = reader.readLine()) != null) {
                synchronized (output) {
                    output.append(line).append("\n");
                }
            }
        } catch (Exception e) {
            synchronized (output) {
                output.append("Erreur de lecture : ").append(e.getMessage()).append("\n");
            }
        }
    }
}
