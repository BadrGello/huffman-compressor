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

    public HashMap<Symbol, Long> getFreqMap(){
        return freqMap;
    }


}
