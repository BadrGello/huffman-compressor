package com.backend;

import lombok.Getter;

import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;

public class TreeBuilder {

    @Getter
    private Node root;
    private HashMap<Symbol, Long> freqMap;
    public TreeBuilder(HashMap<Symbol, Long> freqMap){
        this.freqMap = freqMap;
    }

    public void buildTree(){
        // what if multiple characters have the same frequency? the order inside the q is random
        // so we need a deterministic way to handle that and build the same tree every time
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingLong(Node::getFreq).thenComparingLong(Node::getId));

        int symbolsCount = freqMap.size();
        long idCounter = 0;

        // leaves
        for (Symbol symbol : freqMap.keySet()){
            Node leaf = new Node(freqMap.get(symbol), symbol, idCounter++);
            pq.add(leaf);
        }

        if (symbolsCount == 1){
            Node left = pq.poll();
            this.root = new Node(left, null, left.getFreq(), idCounter++);
            return;
        }

        for (int i = 0; i < symbolsCount - 1; i++){

            Node left = pq.poll();
            Node right = pq.poll();

            Node newNode = new Node(left, right, left.getFreq() + right.getFreq(), idCounter++);

            pq.add(newNode);
        }

        this.root = pq.poll();
    }

    public Node getRoot(){
        return this.root;
    }

}
