package org.example.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CountStringStartingWithChar {
    public static void main(String[] args) {
       List<String> words = Arrays.asList("apple","banana","apricot","cherry");
//
//        long count=words.stream().filter(s-> s.startsWith("a")).count();
//
//        System.out.println(count);

       long count= words.stream().collect(Collectors.filtering(s->s.startsWith("a"),Collectors.counting()));
        System.out.println(count);
    }
}
