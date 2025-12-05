package com.backend;

import java.io.*;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class FileDecompressor {
    private FrequencyMap freqMap;
//    private int freqMapCount;
    private int n; // number of bytes to read per symbol
    private String filePathIn;
    private String filePathOut;
    public FileDecompressor(String filePathIn, String filePathOut){
        this.freqMap = new FrequencyMap();
        this.filePathIn = filePathIn;
        this.filePathOut = filePathOut;
    }


    public void decompressFile(){
        long startTime = System.currentTimeMillis();
        writeUncompressedFile();
        long endTime = System.currentTimeMillis();
        printStatistics(startTime, endTime);
    }

    private void printStatistics(long startTime, long endTime) {
        System.out.println("---------------------------------------");
        System.out.println("Decompression Complete!");
        System.out.println("Output File: " + filePathOut);
        System.out.println("Time taken: " + (endTime - startTime) + " ms");
        System.out.println("---------------------------------------");
    }

    private void writeUncompressedFile(){
        try (
                BufferedInputStream bis = new BufferedInputStream(new FileInputStream(filePathIn));
                BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(filePathOut));
        ){

            // 1 : Read the header -> read: n, number of symbols, tree
            DataInputStream dis = new DataInputStream(bis);

            this.n = dis.readInt();
            long totalSymbols = dis.readLong();

            BitReader bitReader = new BitReader(bis);
            Node root = readTree(bitReader);

            // 2 : Read the actual data
            Node currentNode = root;

            long totalWrittenSymbols = 0L;

            while (totalWrittenSymbols < totalSymbols){
                int bit = bitReader.readBit();
                if (bit == -1) break;

                if (bit == 1) currentNode = currentNode.getRight();
                else currentNode = currentNode.getLeft();

                if (currentNode.isLeaf()){
                    Symbol symbol = currentNode.getSymbol();
                    bos.write(symbol.getBytes(), 0, symbol.getLength());
                    totalWrittenSymbols++;
                    currentNode = root;
                }
            }

        } catch (Exception e){
            System.out.println("Error reading file: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    private Node readTree(BitReader reader) throws IOException {
        int bit = reader.readBit();

        if (bit == 1) {
            // the data after this bit is the symbol data
            int len = reader.readInt();
            byte[] bytes = new byte[n];

            for(int i=0; i<n; i++) {
                bytes[i] = reader.readByte();
            }

            Symbol symbol = new Symbol(bytes, len);

            return new Node(0, symbol, 0);
        } else {
            Node left = readTree(reader);
            Node right = readTree(reader);
            return new Node(left, right, 0, 0);
        }
    }
}
