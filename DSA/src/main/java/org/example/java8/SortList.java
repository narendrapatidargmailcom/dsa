package org.example.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortList {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(4,1,3,2);

        nums.stream().sorted().collect(Collectors.toList()).forEach(s->System.out.println(s));

        // comparator have default method reverseOrder , naturalOrder
        nums.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList()).forEach(s->System.out.println(s));
    }
}
