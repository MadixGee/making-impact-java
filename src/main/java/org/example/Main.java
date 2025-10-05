package org.example;



import java.util.Collection;

public class Main {
    public static void main(String[] args) {
        Demiliter demiliter = new Demiliter();
        Collection<Integer> numbers = demiliter.collect("3,14,1,9,8,12,13,14,15,21,22,23,24,31");
        System.out.println(demiliter.summarizeCollection(numbers));

    }

}
