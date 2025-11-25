package com.backend;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Node {
    private long freq;
    private Symbol symbol;
    // Left is smaller and right is bigger
    private Node left, right;
    private long id;

    Node(long freq, Symbol symbol, long id) {
        this.freq = freq;
        this.symbol = symbol;
        this.left = null;
        this.right = null;
        this.id = id;
    }

    Node(Node left, Node right, long freq, long id) {
        this.freq = freq;
        this.symbol = null;
        this.left = left;
        this.right = right;
        this.id = id;
    }

    public boolean isLeaf(){
        if (symbol != null)
            return true;

        return false;
    }


}
