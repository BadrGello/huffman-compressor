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

    @Override
    public void close() throws IOException {
        inputStream.close();
    }

}
