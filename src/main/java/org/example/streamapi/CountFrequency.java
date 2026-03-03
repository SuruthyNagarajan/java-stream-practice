package org.example.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CountFrequency {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1 ,2 ,3 ,2 ,4 ,1 ,5 ,1);
        list.stream().collect(Collectors.groupingBy(i->i,Collectors.counting())).forEach((key,value)-> System.out.println(key +":"+value ));
    }
}
