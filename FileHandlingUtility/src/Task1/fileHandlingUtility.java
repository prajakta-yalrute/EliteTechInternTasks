package Task1;
/*
 * fileHandlingUtility.java
 *
 * A simple Java program to demonstrate basic file operations:
 * 1. Write to a text file
 * 2. Read from a text file
 * 3. Modify the content of a text file
 *
 * This script uses:
 * - FileWriter for writing/appending
 * - Scanner for reading
 * - Lists for modifying file content
 *
 * Usage:
 * 1. Save as fileHandlingUtility.java
 * 2. Compile: javac fileHandlingUtility.java
 * 3. Run: java fileHandlingUtility
 *
 * After running, the program will create a file named "demo.txt" in the
 * project directory, read its content, modify it, and display the changes.
 */

import java.io.*;
import java.util.*;

public class fileHandlingUtility {

    public static void main(String[] args) throws IOException {
        // Name of the file to work with
        String fileName = "demo.txt";

        // ------------------ 1. WRITE OPERATION ------------------
        FileWriter writer = new FileWriter(fileName); // Overwrites if file exists
        writer.write("Hello World\nThis is a demo file\nJava File Handling Example\n");
        writer.close();
        System.out.println("File written successfully.\n");

        // ------------------ 2. READ OPERATION ------------------
        System.out.println("Reading file:");
        Scanner reader = new Scanner(new File(fileName));
        while (reader.hasNextLine()) {
            System.out.println(reader.nextLine());
        }
        reader.close();

        // ------------------ 3. MODIFY OPERATION ------------------
        // Replace all occurrences of "demo" with "sample"
        List<String> lines = new ArrayList<>();
        Scanner sc = new Scanner(new File(fileName));
        while (sc.hasNextLine()) {
            lines.add(sc.nextLine().replace("demo", "sample"));
        }
        sc.close();

        // Write modified content back to the file
        FileWriter writer2 = new FileWriter(fileName);
        for (String line : lines) {
            writer2.write(line + "\n");
        }
        writer2.close();
        System.out.println("\nFile modified: replaced \"demo\" → \"sample\".\n");

        // ------------------ 4. READ MODIFIED FILE ------------------
        System.out.println("Reading modified file:");
        Scanner reader2 = new Scanner(new File(fileName));
        while (reader2.hasNextLine()) {
            System.out.println(reader2.nextLine());
        }
        reader2.close();
    }
}
