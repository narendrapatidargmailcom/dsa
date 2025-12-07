package org.example.java8;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDublicateList {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1, 2, 2, 3, 3, 3, 4);
        HashSet hashSet = new HashSet();
     //   nums.stream().distinct().collect(Collectors.toList()).forEach(s -> System.out.println(s));
        nums.stream().collect(Collectors.filtering(s -> hashSet.add(s), Collectors.toList())).forEach(s -> System.out.println(s));
    }
}
