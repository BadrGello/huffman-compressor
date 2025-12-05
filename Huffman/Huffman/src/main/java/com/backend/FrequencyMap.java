package com.backend;

import java.util.HashMap;

public class FrequencyMap {

    private HashMap<Symbol, Long> freqMap;
    public FrequencyMap(){
        freqMap = new HashMap<>();
    }

    public void addSymbol(Symbol symbol){
        freqMap.put(symbol, freqMap.getOrDefault(symbol, 0L) + 1);
    }

    // needed for compression, we add the freq directly
    public void addSymbolCount(Symbol symbol, long count){
        freqMap.put(symbol, freqMap.getOrDefault(symbol, 0L) + count);
    }


    public HashMap<Symbol, Long> getFreqMap(){
        return freqMap;
    }

    public void printFreqMap(){
        freqMap.forEach((k, v) -> System.out.println(k.toString() + " : " + v));
    }


}
