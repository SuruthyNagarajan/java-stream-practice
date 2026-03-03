package org.example.streamapi;
import java.util.*;
import java.util.stream.*;

public class EvenOdd {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 15, 20, 25, 30, 35, 40);
        Map<Boolean, List<Integer>> map = list.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.print("Even : ");
        map.get(true).forEach(n -> System.out.print(n + " "));
        System.out.println();
        System.out.print("Odd : ");
        map.get(false).forEach(n -> System.out.print(n + " "));
    }
}