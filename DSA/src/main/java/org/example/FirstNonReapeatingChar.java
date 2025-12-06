package org.example;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonReapeatingChar {
    public static void main(String[] args) {
        String name = "narendra";

        //name.chars().map(c-> (char)c).collect()
//        Map<String,Long> map1 =Stream.of(name).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()));
//       String s= map1.entrySet().stream().filter(e-> e.getValue()==1).findFirst().get().getKey();

       Map<Character,Long> m1=name.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
        Character c=m1.entrySet().stream().filter(e->e.getValue()==1).findFirst().get().getKey();
       System.out.println(c);

    }
}
