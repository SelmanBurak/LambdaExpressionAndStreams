package TASK1;

import java.util.Arrays;
import java.util.Random;

public class Task1Solution {
    public static void main(String[] args) {

        int[] randomNumbers = new Random().ints(10, 1, 101).toArray();

        System.out.print("Generated Array: ");
        Arrays.stream(randomNumbers)
                .forEach(n -> System.out.print(n + " "));

        System.out.println(); // New line for better readability

        int max = Arrays.stream(randomNumbers)
                .max()
                .getAsInt();

        int min = Arrays.stream(randomNumbers)
                .min()
                .getAsInt();

        System.out.println("Maximum value: " + max);
        System.out.println("Minimum value: " + min);
    }
}