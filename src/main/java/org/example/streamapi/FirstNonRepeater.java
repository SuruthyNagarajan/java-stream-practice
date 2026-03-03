package org.example.streamapi;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class FirstNonRepeater {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(4 ,5 ,1 ,2 ,0 ,4, 5, 2);
        Integer firstNonReapeater=list.stream().filter(n-> Collections.frequency(list,n)==1).findFirst().orElse(null);
        System.out.println(firstNonReapeater);
    }
}
