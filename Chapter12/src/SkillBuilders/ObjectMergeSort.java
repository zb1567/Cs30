
package SkillBuilders;

import java.util.Scanner;

/*
 * Program: ObjectMergeSort.java
 * Last Date of this Revision: November 26, 2026
 * Purpose: Sorts objects using merge sort.
 * Author: Your Name
 * School: Your School
 * Course: Computer Programming 30
 */

/**
 * Sorts comparable objects using recursion.
 */
public class ObjectMergeSort
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int numItems = input.nextInt();
        String[] test = new String[numItems];

        for (int i = 0; i < test.length; i++)
        {
            System.out.print("Enter word: ");
            test[i] = input.next();
        }

        System.out.println("Unsorted:");
        displayArray(test);

        mergeSort(test, 0, test.length - 1);

        System.out.println("Sorted:");
        displayArray(test);

        input.close();
    }

    /**
     * Displays the elements of an array.
     * @param items array to display
     */
    public static void displayArray(Comparable[] items)
    {
        for (int i = 0; i < items.length; i++)
        {
            System.out.print(items[i] + " ");
        }
        System.out.println();
    }

    /**
     * Merges two sorted sections of an array.
     * @param items array of objects
     * @param start starting position
     * @param mid middle position
     * @param end ending position
     */
    private static void merge(Comparable[] items, int start, int mid, int end)
    {
        Comparable[] temp = new Comparable[items.length];

        int pos1 = start;
        int pos2 = mid + 1;
        int spot = start;

        while (!(pos1 > mid && pos2 > end))
        {
            if (pos1 > mid || (pos2 <= end &&
                items[pos2].compareTo(items[pos1]) < 0))
            {
                temp[spot] = items[pos2];
                pos2++;
            }
            else
            {
                temp[spot] = items[pos1];
                pos1++;
            }
            spot++;
        }

        for (int i = start; i <= end; i++)
        {
            items[i] = temp[i];
        }
    }

    /**
     * Sorts objects using recursive merge sort.
     * @param items array to sort
     * @param start starting position
     * @param end ending position
     */
    public static void mergeSort(Comparable[] items, int start, int end)
    {
        if (start < end)
        {
            int mid = (start + end) / 2;
            mergeSort(items, start, mid);
            mergeSort(items, mid + 1, end);
            merge(items, start, mid, end);
        }
    }
}
