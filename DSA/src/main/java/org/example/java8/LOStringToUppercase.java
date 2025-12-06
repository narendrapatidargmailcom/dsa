package org.example.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LOStringToUppercase {
    public static void main(String[] args) {
        //approch 1
         List<String> names = Arrays.asList("java","stream","api");
         names=names.stream().map(s->s.toUpperCase()).collect(Collectors.toList());
         System.out.println(names);

        //approch 2

        List<String> names1 = Arrays.asList("java","stream","api");
        names1=names1.stream().collect(Collectors.mapping(String::toUpperCase,Collectors.toList()));

        System.out.println(names1);


    }
}
