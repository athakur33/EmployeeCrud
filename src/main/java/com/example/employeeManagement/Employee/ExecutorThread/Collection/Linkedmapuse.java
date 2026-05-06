package com.example.employeeManagement.Employee.ExecutorThread.Collection;

import java.util.LinkedHashMap;
import java.util.Map;

public class Linkedmapuse {

    public static void main(String[] args) {

        LinkedHashMap<String, Integer> mapMarks
                = new LinkedHashMap<>(4,0.5f,true);
        mapMarks.put("Subham",94);
        mapMarks.put("Amit",95);
        mapMarks.put("Mitu",90);
        mapMarks.put("Mehul",89);

        for(Map.Entry<String,Integer> rec : mapMarks.entrySet()){
            System.out.println(rec.getKey()+" : "+rec.getValue());
        }

        System.out.println("==============LRU usage=====================");

        mapMarks.get("Amit");
        mapMarks.get("Mehul");
        mapMarks.get("Subham");

        for(Map.Entry<String,Integer> rec : mapMarks.entrySet()){
            System.out.println(rec.getKey()+" : "+rec.getValue());
        }

        System.out.println(mapMarks.size());




    }
}
