package org.example.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MaxElementInList {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,3,4);
        int sum=nums.stream().mapToInt(s-> (int)s).max().getAsInt();
        System.out.println(sum);
// approach 2
        List<Integer> nums2 = Arrays.asList(3,7,2,9,5);
        int max = nums2.stream().reduce(Integer::max).orElseThrow();
        System.out.println(max);
    }
}
