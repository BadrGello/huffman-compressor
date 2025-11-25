package com.backend;

import java.util.Arrays;

public class Symbol {
    private byte[] symbol;
    private int length;

    public Symbol(byte[] symbol, int length){
        this.symbol = Arrays.copyOf(symbol, symbol.length);
        this.length = length;
    }

    public byte[] getSymbol(){
        return symbol;
    }
    public int getLength(){
        return length;
    }

    // To check equality of 2 symbols ( "ABS" == "ABS" ? )
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (! (obj instanceof Symbol)) return false;
        Symbol other = (Symbol) obj;
        return this.length == other.length && Arrays.equals(this.symbol, other.symbol);
    }

    @Override
    public int hashCode(){
        return Arrays.hashCode(symbol);
    }


}
