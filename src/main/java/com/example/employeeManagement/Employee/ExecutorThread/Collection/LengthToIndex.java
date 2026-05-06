package com.example.employeeManagement.Employee.ExecutorThread.Collection;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class LengthToIndex {

    public static void main(String[] args) {

        String str = "This is a sample text";
        //List<String> list = Arrays.stream(str.split(" ")).toList();
        //System.out.println(list);
        //IntStream.range(0.list.size()).boxed().
        //        collect(Collectors.toMap(i -> i, i))
        String[] words = str.split(" ");
        //System.out.println(words);

        for(String word : words)
            System.out.println(word);

        Map<Integer, Integer> collect = IntStream.range(0, words.length).boxed()
                .collect(Collectors.toMap(i -> i, i -> words[i].length()));
        System.out.println(collect);
    }
}
