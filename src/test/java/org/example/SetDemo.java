package org.example;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetDemo {

    public static void main(String[] args) {

        Set<Integer> s = new HashSet<>(); // No Order
        Set<Integer> lhs = new LinkedHashSet<>(); // Maintains Insertion Order
        Set<Integer> ths = new TreeSet<>(); //Sorted Array

        s.add(10);
        s.add(20);
        s.add(20);
        s.add(7);

        lhs.add(10);
        lhs.add(20);
        lhs.add(20);
        lhs.add(7);

        ths.add(10);
        ths.add(20);
        ths.add(20);
        ths.add(7);


        System.out.println(s);
        System.out.println(lhs);
        System.out.println(ths);

    }

}
