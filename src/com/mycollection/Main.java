/**
 *  Java program to store numbers in ArrayList..
 */

package com.mycollection;

import java.util.ArrayList;
import java.util.List;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Create.
        List<Integer> numbers = new ArrayList<>();

        // Add.
        numbers.add(0);
        numbers.add(8);
        numbers.add(7);
        numbers.add(5);
        numbers.add(6);
        numbers.add(4);
        numbers.add(3);
        numbers.add(1);

        // Display.
        System.out.println(numbers); // Output: [0, 8, 7, 5, 6, 4, 3, 1]

        //Update.
        numbers.add(2);

        // Display sorted.
        numbers.stream().sorted().forEach(System.out::println);

        // Clear.
        numbers.clear();

    }
}