package org.example.java8;

import java.util.Arrays;
import java.util.List;

public class nonMatch {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("cat","dog");
        boolean noneLongerThan5 = words.stream().noneMatch(s ->
                s.length() > 5);
        System.out.println(noneLongerThan5);
    }
}
