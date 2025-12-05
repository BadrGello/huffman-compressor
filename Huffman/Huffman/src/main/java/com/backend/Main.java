package com.backend;

// TODO:
// Suitable data structure (priority queue -> min heap) #DONE
// Frequency #DONE
// File class to handle reading and writing files #DONE
// Build the tree using the algo in the lecture #DONE
// Compress #DONE
// Decompress #DONE
// Collect statistics from the input file first
// Store a representation of the codewords in the compressed file #DONE
// Frequencies and finding codewords for n bytes (not just 1) #DONE

// Analysis after finishing

import java.io.File;
import java.util.HashMap;

public class Main {
    private static final String id = "";

    public static void main(String[] args) {

        String command = args[0];
        String filePath = args[1];

        if (command.equals("c")) {
            // Compression Mode: java -jar huffman.jar c <path> <n>
            int n = Integer.parseInt(args[2]);
            File inFile = new File(filePath);
            String fileName = inFile.getName();
            String parentDir = inFile.getParent();

            String outName = id + "." + n + "." + fileName + ".hc";
            String filePathOut;

            if (parentDir != null) {
                filePathOut = parentDir + File.separator + outName;
            } else {
                filePathOut = outName;
            }

            FileCompressor compressor = new FileCompressor(n, filePath, filePathOut);
            compressor.compressFile();

        } else if (command.equals("d")) {
            // Decompression Mode: java -jar huffman.jar d <path>

            File inFile = new File(filePath);
            String name = inFile.getName();
            String parent = inFile.getParent();

            String filePathOut = name;
            if (filePathOut.endsWith(".hc")) filePathOut = filePathOut.substring(0, filePathOut.length()-3);

            filePathOut = "extracted." + filePathOut;

            if (parent != null) {
                filePathOut = parent + File.separator + filePathOut;
            }

            FileDecompressor decompressor = new FileDecompressor(filePath, filePathOut);
            decompressor.decompressFile();

        }
    }

}