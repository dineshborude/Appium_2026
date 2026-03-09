package org.example;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicatesCharacters {

    public static void removeDuplicate(String str) {

        char[] arr = str.toCharArray();
        Set<Character> set= new HashSet<>();

        for (char c : arr) {
            set.add(c);
        }

        System.out.println(set);
    }

    public static void main(String[] args) {
        String str = "abcabcd";
        removeDuplicate(str);
    }
}
