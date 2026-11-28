package in.co.rays.basics;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;


import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;


import java.io.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class FileSplitAndMerge {

    public static void main(String[] args) {

        Path inputFile = Paths.get("input.txt");
        Path mergedFile = Paths.get("merged.txt");

        try {

            // Step 1: Create input file if not available
            if (Files.notExists(inputFile)) {
                Files.writeString(inputFile,
                    "Ram shyam sundar and amit",
                    StandardCharsets.UTF_8);
            }

            // Step 2: Read input file
            String content = Files.readString(
                inputFile, StandardCharsets.UTF_8);

            // Step 3: Split names
            String[] names = content.trim().split("\\s+");

            List<Path> createdFiles = new ArrayList<>();

            // Step 4: Create one file for each name
            for (String name : names) {

                if (name.equalsIgnoreCase("and")) {
                    continue;
                }

                Path nameFile = Paths.get(name + ".txt");

                Files.writeString(
                    nameFile,
                    name,
                    StandardCharsets.UTF_8);

                createdFiles.add(nameFile);

                System.out.println(
                    "File created: " + nameFile);
            }

            // Step 5: Merge all individual files
            try (BufferedWriter writer =
                Files.newBufferedWriter(
                    mergedFile, StandardCharsets.UTF_8)) {

                for (Path file : createdFiles) {

                    String fileContent = Files.readString(
                        file, StandardCharsets.UTF_8);

                    writer.write(fileContent);
                    writer.newLine();
                }
            }

            System.out.println(
                "\nAll individual files merged successfully!");

            System.out.println(
                "Final file: " + mergedFile.toAbsolutePath());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
