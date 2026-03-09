package org.example;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RemoveDuplicateNumbers {



    public static void returnUnique(int[] numbers) {

       Set<Integer> set = new HashSet<>();

       for(int n : numbers) {
           set.add(n);
       }

        System.out.println(set);
    }

    public static void main(String[] args) {
        int[] numbers = {1,2,3,4,5,1,2,3};
        returnUnique(numbers);
    }

}
