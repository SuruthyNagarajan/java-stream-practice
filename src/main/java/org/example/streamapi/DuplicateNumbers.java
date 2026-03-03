package org.example.streamapi;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class DuplicateNumbers {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10 ,20,30 ,40 ,10 ,50 ,30);
        list.stream().filter(n-> Collections.frequency(list,n)>1).distinct().forEach(System.out::println);
    }
}
