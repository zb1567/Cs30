
package SkillBuilders;

import java.util.ArrayList;
import java.util.Arrays;

/*
 * Program: ArrayListSort.java
 * Last Date of this Revision: November 25, 2026
 * Purpose: Sorts an ArrayList using selection sort.
 * Author: Your Name
 * School: Your School
 * Course: Computer Programming 30
 */

/**
 * Sorts Double objects from smallest to largest.
 */
public class ArrayListSort
{
    /**
     * Sorts an ArrayList using selection sort.
     * @param numbers list of numbers to sort
     */
    public static void selectionSort(ArrayList<Double> numbers)
    {
        for (int i = 0; i < numbers.size() - 1; i++)
        {
            int smallest = i;

            for (int j = i + 1; j < numbers.size(); j++)
            {
                if (numbers.get(j).compareTo(numbers.get(smallest)) < 0)
                {
                    smallest = j;
                }
            }

            Double temp = numbers.get(i);
            numbers.set(i, numbers.get(smallest));
            numbers.set(smallest, temp);
        }
    }

    public static void main(String[] args)
    {
        ArrayList<Double> numbers =
            new ArrayList<Double>(Arrays.asList(VALUES));

        System.out.println("Unsorted: " + numbers);

        selectionSort(numbers);

        System.out.println("Sorted: " + numbers);
    }

    private static final Double[] VALUES =
        {8.5, 3.2, 9.7, 1.4, 5.6};
}
