package com.backend;

import java.io.*;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class FileCompressor {

    private FrequencyMap freqMap;
    private int n; // number of bytes to read per symbol
    private String filePathIn;
    private String filePathOut;
    public FileCompressor(int n, String filePathIn, String filePathOut){
        this.freqMap = new FrequencyMap();
        this.n = n;
        this.filePathIn = filePathIn;
        this.filePathOut = filePathOut;
    }

    public void compressFile(){
        long startTime = System.currentTimeMillis();
        readFile();
//        freqMap.printFreqMap(); // correct
        TreeBuilder tb = new TreeBuilder(freqMap.getFreqMap());
        tb.buildTree();
        Node root = tb.getRoot();
        Encoder encoder = new Encoder();
        encoder.encode(root);
//        encoder.printCodeMap(); // correct
        HashMap<Symbol, String> codeMap = encoder.getCodeMap();
        writeFile(codeMap, root);
        long endTime = System.currentTimeMillis();
        printStatistics(startTime, endTime);
    }

    private void printStatistics(long startTime, long endTime) {
        File original = new File(filePathIn);
        File compressed = new File(filePathOut);

        long originalSize = original.length();
        long compressedSize = compressed.length();
        double ratio = (double) compressedSize / originalSize;
        long duration = endTime - startTime;

        System.out.println("---------------------------------------");
        System.out.println("Compression Complete!");
        System.out.println("Output File: " + compressed.getAbsolutePath());
        System.out.println("Time taken: " + duration + " ms");
        System.out.println("Original Size: " + originalSize + " bytes");
        System.out.println("Compressed Size: " + compressedSize + " bytes");
        System.out.printf("Compression Ratio: %.4f (%.2f%%)\n", ratio, (ratio * 100));
        System.out.println("---------------------------------------");
    }

    // Build the frequency map from the file
    private void readFile(){
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(this.filePathIn))){
            byte[] buffer = new byte[n];
            int readBytesCount;
            // read up until the buffer is filled, what if we're at the last chunk? pad it with zeros,
            // Arrays.copyOf handles the padding if the size > buffer.size
            while ((readBytesCount = bis.read(buffer)) != -1){

//                if (readBytesCount < n) {
//                    Arrays.fill(buffer, readBytesCount, n, (byte)0);
//                }

                Symbol symbol = new Symbol(Arrays.copyOf(buffer, n), readBytesCount);
                freqMap.addSymbol(symbol);
            }

        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    private void writeFile(HashMap<Symbol, String> codeMap, Node root){
        // need to write a dictionary (header).
        // need to include some more info
        // the last chunk of data?
        try (
                BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(filePathOut));
                BufferedInputStream bis = new BufferedInputStream(new FileInputStream(filePathIn))
        ){

            // 1 : Write the header -> write: n, number of symbols (all not just unique), tree
            DataOutputStream dos = new DataOutputStream(bos);

            dos.writeInt(n);
            dos.writeLong(root.getFreq());
            dos.flush();

            BitWriter bitWriter = new BitWriter(bos);

            writeTree(root, bitWriter);

            // 2 : write the actual coded data
            byte[] buffer = new byte[n];
            int readBytesCount;

            while ((readBytesCount = bis.read(buffer)) != -1) {
                // pad with zeroes if we're at the last chunk
//                if (readBytesCount < n) Arrays.fill(buffer, readBytesCount, n, (byte)0);

                Symbol symbol = new Symbol(Arrays.copyOf(buffer, n), readBytesCount);
                String code = codeMap.get(symbol);

                // this shouldn't happen but still
                if (code == null) throw new RuntimeException("Symbol not found");
                bitWriter.writeCode(code);
            }
            bitWriter.close();
        }
        catch (Exception e){
            System.out.println("Error reading file: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    private void writeTree(Node node, BitWriter writer) throws IOException {
        if (node.isLeaf()) {
            // mark the leaf node with 1
            writer.writeBit('1');

            writer.writeInt(node.getSymbol().getLength());

            byte[] bytes = node.getSymbol().getBytes();
            for (byte b : bytes) {
                writer.writeByte(b);
            }

        } else {
            // mark the internal node with 0
            writer.writeBit('0');
            writeTree(node.getLeft(), writer);
            writeTree(node.getRight(), writer);
        }
    }

}
