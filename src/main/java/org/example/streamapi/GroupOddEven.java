package org.example.streamapi;

import java.util.*;
import java.util.stream.*;

public class GroupOddEven {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(5, 10, 15, 20, 25, 30);
        Map<String, List<Integer>> result = list.stream().collect(Collectors.groupingBy(n -> n % 2 == 0 ? "Even" : "Odd"));
        System.out.print("Even : ");
        result.get("Even").forEach(n -> System.out.print(n + " "));
        System.out.println();
        System.out.print("Odd : ");
        result.get("Odd").forEach(n -> System.out.print(n + " "));
    }
}