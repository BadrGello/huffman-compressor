package com.backend;

import lombok.Getter;

import java.util.HashMap;

public class Encoder {
    @Getter
    HashMap<Symbol, String> codeMap; // dictionary
    public Encoder(){
        this.codeMap = new HashMap<>();
    }

    public void encode(Node tree){
        traverse(tree, new StringBuilder());
    }

    private void traverse(Node node, StringBuilder code){
        if (node == null) return;
        if (node.isLeaf()) {
            codeMap.put(node.getSymbol(), code.toString());
            return;
        }

        traverse(node.getLeft(), code.append("0"));
        code.deleteCharAt(code.length() - 1);
        traverse(node.getRight(), code.append("1"));
        code.deleteCharAt(code.length() - 1);

    }

    public HashMap<Symbol, String> getCodeMap(){
        return this.codeMap;
    }

    public void printCodeMap() {
        codeMap.forEach((k, v) -> System.out.println(k.toString() + " : " + v));
    }





}
