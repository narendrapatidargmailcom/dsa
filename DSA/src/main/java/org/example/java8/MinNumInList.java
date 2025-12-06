package org.example.java8;

import java.util.Arrays;
import java.util.List;

public class MinNumInList {
    public static void main(String[] args) {
        //approach 1
        List<Integer> nums = Arrays.asList(1,2,3,4);
        int sum=nums.stream().mapToInt(s-> (int)s).min().getAsInt();
        System.out.println(sum);
        //approach 2
        List<Integer> nums2 = Arrays.asList(1,2,3,4);
        int sum2=nums2.stream().reduce(Integer::min).orElseThrow();
        System.out.println(sum2);

    }
}
