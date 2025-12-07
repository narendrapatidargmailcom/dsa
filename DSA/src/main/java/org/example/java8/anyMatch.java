package org.example.java8;

import java.util.Arrays;
import java.util.List;

public class anyMatch {
    public static void main(String[] args) {
        //approach 1
        List<Integer> nums = Arrays.asList(1,3,5,7);
        boolean b=nums.stream().anyMatch(s->s%2==0);
        System.out.println(b);

        //approach 2
        List<Integer> nums1 = Arrays.asList(1,3,5,8);
        boolean b1= nums1.stream().filter(s->s%2==0).findAny().isPresent();
        System.out.println(b1);
    }
}
