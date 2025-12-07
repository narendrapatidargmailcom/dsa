package org.example.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FilterNULLFromList {
    public static void main(String[] args) {

//        List<Integer> list = Arrays.asList(1,2,null,4,null,6);
//        list=list.stream().filter(s-> (s!=null)).collect(Collectors.toList());
//        System.out.println(list);

        List<String> list1 = Arrays.asList("a", null, "b", null, "c");
        List<String> nonNull = list1.stream().flatMap(s -> s == null ?
                Stream.empty() : Stream.of(s)).collect(Collectors.toList());
        System.out.println(nonNull);

    }
}
