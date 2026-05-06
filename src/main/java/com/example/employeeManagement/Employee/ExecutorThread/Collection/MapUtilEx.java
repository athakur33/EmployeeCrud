package com.example.employeeManagement.Employee.ExecutorThread.Collection;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MapUtilEx {

    public static void main(String[] args) {
        //Map<String, Integer> mapMarks = new LinkedHashMap<>();
        Map<String, Integer> mapMarks = new HashMap<>();

        mapMarks.put("Subham",94);
        mapMarks.put("Amit",95);
        mapMarks.put("Mitu",90);
        mapMarks.put("Mehul",89);
        mapMarks.put("Vishal",90);
        mapMarks.put("Tushar",98);
        System.out.println("Original Map: " + mapMarks);

       // for(Map.Entry<String, Integer> rec : mapMarks.entrySet())
       // {
       //     System.out.println("Student name: "+rec.getKey()+" Marks obtained :"+rec.getValue());
       //     System.out.println(rec.getKey().hashCode()+" "+rec.getValue());
       // }

        //convert map to stream then to list of maps
        List<Map<String, Integer>> list = Stream.of(mapMarks).collect(Collectors.toList());
        System.out.println("List of Maps: " + list);

        // Convert List of Maps back to a single Map
        Map<String, Integer> convertedMap = list.stream()
                .flatMap(map -> map.entrySet().stream())
                .peek(System.out::println)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (existing, replacement) -> existing
                        // In case of duplicate keys, keep existing
                ));

        System.out.println("Converted back to Map: " + convertedMap);

        // Alternative: If you want to preserve order using LinkedHashMap
        Map<String, Integer> linkedHashMap = list.stream()
                .flatMap(map -> map.entrySet().stream())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (oldValue, newValue) -> oldValue,
                        LinkedHashMap::new
                ));

        System.out.println("LinkedHashMap (preserves order): " + linkedHashMap);

        // If you want to convert List of Maps to List of entries or process further
        list.stream()
                .flatMap(map -> map.entrySet().stream())
                .forEach(entry ->
                        System.out.println("Entry: " + entry.getKey() + "=" + entry.getValue()));
    }
}