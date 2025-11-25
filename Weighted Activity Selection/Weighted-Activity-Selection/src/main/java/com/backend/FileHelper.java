package com.backend;

import lombok.Setter;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileHelper {

    public int[] s;
    public int[] f;
    public int[] w;
    public int n;

    public FileHelper(){}

    public void readFile(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);

        this.n = Integer.parseInt(lines.get(0).trim());

        this.s = new int[n];
        this.f = new int[n];
        this.w = new int[n];

        for (int i = 0; i < n; i++) {
            String line = lines.get(i + 1).trim();
            String[] parts = line.split("\\s+");

            this.s[i] = Integer.parseInt(parts[0]);
            this.f[i] = Integer.parseInt(parts[1]);
            this.w[i] = Integer.parseInt(parts[2]);
        }
    }

    public void writeFile(Path inputPath, long maxWeight, String id) throws IOException {

        String fileName = inputPath.getFileName().toString();
        String base = fileName.contains(".")
                ? fileName.substring(0, fileName.lastIndexOf('.'))
                : fileName;

        String outName = base + "_" + id + ".out";

        Path outPath = inputPath.getParent().resolve(outName);

        Files.writeString(outPath, String.valueOf(maxWeight));
    }

}
