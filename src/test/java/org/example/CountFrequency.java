package org.example;

import java.util.HashMap;
import java.util.Map;

public class CountFrequency {

    public static void countFreq(String str) {

        Map<Character,Integer> map = new HashMap<>();
        char[] arr = str.toCharArray();

        for(char c : arr) {

            map.put(c, map.getOrDefault(c,0)+1);
        }

        System.out.println(map);
    }

    public static void main(String[] args) {
        countFreq("banana");
    }
}
