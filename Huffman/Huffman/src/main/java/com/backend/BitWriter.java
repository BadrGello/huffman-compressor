package com.backend;

import java.io.IOException;
import java.io.OutputStream;

// the close() function is called automatically once the try-catch block is exited
public class BitWriter implements AutoCloseable {

    private OutputStream outputStream;
    private int currentByte = 0; // our buffer for bits (8 bits)
    private int bitsFilled = 0;

    public BitWriter(OutputStream outputStream){
        this.outputStream = outputStream;
    }

    // takes huffman code of bits ("1001") and writes it
    public void writeCode(String code) throws IOException{
        char[] bitsChar = code.toCharArray();
        for (char bit : bitsChar){
            writeBit(bit);
        }
    }

    public void writeBit(char bit) throws IOException{

        currentByte  = currentByte << 1;
        currentByte = currentByte | (bit == '1' ? 1 : 0);
//        if (bit == '1') currentByte = currentByte | 1;
        bitsFilled++;
        if (bitsFilled == 8){
            outputStream.write(currentByte);
            currentByte = 0;
            bitsFilled = 0;
        }
    }

    public void writeByte(byte byteToWrite) throws IOException{
        for (int i=7; i>=0; i--){
            int bit = (byteToWrite >> i) & 1;
            writeBit(bit == 1 ? '1' : '0');
        }
    }

    public void writeInt(int value) throws IOException {
        for (int i = 31; i >= 0; i--) {
            writeBit(((value >> i) & 1) == 1 ? '1' : '0');
        }
    }

    @Override
    public void close() throws IOException {
        if (bitsFilled > 0){
            // shift to pad with zeros: "101" becomes "10100000"
           currentByte = currentByte << (8 - bitsFilled);
           outputStream.write(currentByte);
        }

        outputStream.flush();
    }

}
