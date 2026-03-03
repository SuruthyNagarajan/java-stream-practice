package org.example.streamapi;

import java.util.Arrays;
import java.util.List;

public class NumbersWithDigitOne {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(10 ,15 ,23 ,11 ,45 ,19 ,30);
        list.stream().map(String::valueOf).filter(s->s.startsWith("1")).forEach(System.out::println);
    }
}
