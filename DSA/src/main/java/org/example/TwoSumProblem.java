package org.example;

import java.util.*;

public class TwoSumProblem {
    public static void main(String[] args) {
     //   nums = [2, 7, 11, 15], target = 9
        int target =9;
        List<Integer> integers = Arrays.asList(2, 7, 11, 15);

        Set<Integer> h1 = new HashSet<>();

        for(int val:integers){
           int com = target - val;
           if(h1.contains(com)){
               System.out.println(com+"+ "+val);
           }else {
               h1.add(val);
           }

        }

    }
}
