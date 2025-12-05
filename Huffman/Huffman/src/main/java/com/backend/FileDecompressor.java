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

            // 1 : Read the header, read: n, number of symbols, symbol(i).length, symbol(i).bytes, symbol(i).freq
            DataInputStream dis = new DataInputStream(bis);

            this.n = dis.readInt();
            int symbolsCount = dis.readInt();

            for (int i = 0; i < symbolsCount; i++){
                int symbolLength = dis.readInt();
                byte[] symbolBytes = new byte[n];
                dis.readFully(symbolBytes); // since where padding, we need to read whole n bytes
                Symbol symbol = new Symbol(symbolBytes, symbolLength);
                long freq = dis.readLong();
                this.freqMap.addSymbolCount(symbol, freq);
            }

            TreeBuilder tb = new TreeBuilder(this.freqMap.getFreqMap());
            tb.buildTree();
            Node root = tb.getRoot();

            // 2 : we traverse the file bit by bit and with doing so, traverse the tree, until we hit a leaf, then we know the symbol
            long totalSymbols = root.getFreq();
            long totalWrittenSymbols = 0L;
            BitReader bitReader = new BitReader(bis);
            Node currentNode = root;

            while (totalWrittenSymbols < totalSymbols){
                int bit = bitReader.readBit();

                // again, this should not happen
                if (bit == -1){
                    throw new IOException("Error reading file");
                }

                if (bit == 1){
                    currentNode = currentNode.getRight();
                }
                else {
                    currentNode = currentNode.getLeft();
                }

                if (currentNode.isLeaf()){
                    Symbol symbol = currentNode.getSymbol();
                    byte[] bytes = symbol.getBytes();
                    bos.write(bytes, 0, symbol.getLength()); // we write up until the real length not the padded length of bytes
                    totalWrittenSymbols++;
                    currentNode = root;
                }

            }
        } catch (Exception e){
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
