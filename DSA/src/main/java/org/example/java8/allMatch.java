package org.example.java8;

import java.util.Arrays;
import java.util.List;

public class allMatch {
    public static void main(String[] args) {
        //approach 1
        List<Integer> nums = Arrays.asList(1,3,3,7);
        boolean b=nums.stream().allMatch(s-> (s%2==0));
        System.out.println(b);

    }
}
