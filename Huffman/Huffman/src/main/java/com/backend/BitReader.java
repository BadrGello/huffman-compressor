package com.backend;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class BitReader implements AutoCloseable{

    private InputStream inputStream;
    private int currentByte = 0; // our buffer for bits (8 bits)
    private int bitsRemain = 0;

    public BitReader(InputStream inputStream){
        this.inputStream = inputStream;
    }

    public int readBit() throws IOException{
        if (bitsRemain == 0){
            currentByte = inputStream.read();
            bitsRemain = 8;
        }

        // shift right bitsRemain - 1 each time -> "10100000", we get 1 then 0 then 1
        bitsRemain--;
        return (currentByte >> bitsRemain) & 1;
    }

    public byte readByte() throws IOException{
        int byteRead = 0;
        for (int i = 0; i < 8; i++) {
            int bit = readBit();
            byteRead = (byteRead << 1) | bit;
        }
        return (byte) byteRead;
    }
    // In BitReader
    public int readInt() throws IOException {
        int val = 0;
        for (int i = 0; i < 32; i++) {
            val = (val << 1) | readBit();
        }
        return val;
    }
    @Override
    public void close() throws IOException {
        inputStream.close();
    }

}
