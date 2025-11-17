package com.learn.day10.io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ClassicIODemo {

    public static void main(String[] args) {
        String inputFile = "input.txt";
        String outputFile = "output.txt";

        // Create a dummy input file for the demo
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(inputFile))) {
            writer.write("hello world\n");
            writer.write("java i/o is powerful\n");
            System.out.println("Created dummy input file: " + inputFile);
        } catch (IOException e) {
            System.err.println("Error creating input file: " + e.getMessage());
            return;
        }

        // --- Read, process, and write using classic I/O ---
        System.out.println("\nReading from " + inputFile + " and writing uppercase to " + outputFile);
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            
            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line.toUpperCase());
                writer.newLine();
            }
            System.out.println("File processing complete.");

        } catch (IOException e) {
            System.err.println("An I/O error occurred: " + e.getMessage());
        }
    }
}
