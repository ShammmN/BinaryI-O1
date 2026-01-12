/*
 * Name: Binary I/O Exercise 1
 * Purpose: Write a program to create a file named Exercise17_01.txt if it does not exist. 
 * Append new data to it if it already exists. Write 100 integers created randomly into the file using text I/O. Integers are separated by a space.
 * Programmer: Sham Nemer
 * Date: 01 / 12 / 2026
 */

import java.io.*;

/**
 * Exercise 1: Write 100 random integers to a text file
 * 
 * Requirements:
 * - Create a file named Exercise17_01.txt if it does not exist
 * - If the file already exists, APPEND new data (don't overwrite)
 * - Write 100 integers created randomly (use Math.random())
 * - Integers should be separated by a space
 * - Use text I/O (PrintWriter)
 * 
 * @author Sham Nemer
 */

public class binaryIO {
    
    public static void main(String[] args) throws IOException {
        // TODO: Create a File object for "Exercise17_01.txt"
        File file = new File("Exercise17_01.txt");
        
        // TODO: Create PrintWriter in APPEND mode 
       // Hint: Use FileWriter with append parameter set to true
        PrintWriter output = new PrintWriter(new FileWriter(file, true));

        // TODO: Generate and write 100 random integers to the file
        // Hint: Use Math.random() to generate random integers
        // Hint: Separate integers with a space
        for (int i = 0; i < 100; i++) {
            int randomInt = (int)(Math.random() * 100); // Generates random integer between 0 and 99
            output.print(randomInt + " "); // Writes the integer and adds a space after to separate from other integers
        }

        // TODO: Close the file (or use try-with-resources)

        output.close();
        
        System.out.println("100 random integers written to Exercise17_01.txt");
    }
}