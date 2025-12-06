package org.example.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SumOfList {
    public static void main(String[] args) {
        //approach 1
        List<Integer> nums = Arrays.asList(1,2,3,4);
        int num=nums.stream().collect(Collectors.summingInt(s->s));
        System.out.println(num);

        //approach 2
        List<Integer> nums1 = Arrays.asList(1,2,3,4);
        // map to int convert it into the intStream
        int sum=nums1.stream().mapToInt(s-> (int)s).sum();
        System.out.println(sum);

        //approach 3
        List<Integer> nums3 = Arrays.asList(1,2,3,4);
        int sum3 = nums3.stream().reduce(0, Integer::sum);
        System.out.println(sum3);
    }
}
