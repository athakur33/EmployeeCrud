package com.example.employeeManagement.Employee.ExecutorThread.Collection;

import java.util.LinkedHashMap;
import java.util.Map;

//use case h ki we can only accomadate 3 entries , so jaise hi 4th entry aaye so we should remove the least recently used
public class LRUCache<K,V> extends LinkedHashMap<K,V> {

    private int capacity;

    public LRUCache(int capacity){
        super(capacity,0.75f,true); //calling super overloaded method
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }

    public static void main(String[] args) {

        LRUCache<String, Integer> mapMarks = new LRUCache<>(3);
        mapMarks.put("Subham",94);
        mapMarks.put("Amit",95);
        mapMarks.put("Mitu",90);
        System.out.println("before cache: "+ mapMarks);

        mapMarks.get("Subham");
        mapMarks.put("Mehul",89);

        System.out.println("After cache: "+ mapMarks);
    }


}
