package org.example.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EvenNum1 {
    public static void main(String[] args) {
        //approch 1
        List<Integer> list = Arrays.asList(1,2,3,4,5,6);
        List<Integer> even=list.stream().filter(n->n%2==0).collect(Collectors.toList());
        System.out.println(even);

        //approch 2
        List<Integer> list1 = Arrays.asList(1,2,3,4,5,6);
        List<Integer> even1=list1.stream().collect(Collectors.filtering(n->n%2==0,Collectors.toList()));
        System.out.println(even1);
    }
}
