package com.backend;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
        Path inputPath = Paths.get(args[0]);
        String id = "";
        FileHelper fh = new FileHelper();
        try {
            fh.readFile(inputPath);
        }
        catch (Exception e) {
            e.printStackTrace();
        }

        Algorithm algo = new Algorithm();
        long maxW = algo.solve(fh.s, fh.f, fh.w);

        try {
            fh.writeFile(inputPath, maxW, id);
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}