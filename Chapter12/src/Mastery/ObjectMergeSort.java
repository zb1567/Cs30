
package Mastery;

import java.util.Arrays;

/*
 * Program: ObjectMergeSort.java
 * Last Date of this Revision: November 26, 2026
 * Purpose: Sorts objects using recursive merge sort.
 * Author: Your Name
 * School: Your School
 * Course: Computer Programming 30
 */

/**
 * Sorts objects using merge sort.
 */
public class ObjectMergeSort
{
    public static void main(String[] args)
    {
        String[] words = {"Orange", "Apple", "Banana", "Grape", "Cherry"};

        System.out.println("Before sorting: " + Arrays.toString(words));
        mergeSort(words, 0, words.length - 1);
        System.out.println("After sorting: " + Arrays.toString(words));
    }

    /**
     * Recursively sorts an array of objects.
     * @param <T> comparable object type
     * @param items array to sort
     * @param start starting position
     * @param end ending position
     */
    public static <T extends Comparable<T>> void mergeSort(
        T[] items, int start, int end)
    {
        if (start < end)
        {
            int mid = start + (end - start) / 2;

            mergeSort(items, start, mid);
            mergeSort(items, mid + 1, end);
            merge(items, start, mid, end);
        }
    }

    /**
     * Combines two sorted sections of an array.
     * @param <T> comparable object type
     * @param items array of objects
     * @param start starting position
     * @param mid middle position
     * @param end ending position
     */
    private static <T extends Comparable<T>> void merge(
        T[] items, int start, int mid, int end)
    {
        T[] temp = items.clone();

        int pos1 = start;
        int pos2 = mid + 1;
        int spot = start;

        while (!(pos1 > mid && pos2 > end))
        {
            if (pos2 > end ||
                (pos1 <= mid && items[pos1].compareTo(items[pos2]) <= 0))
            {
                temp[spot] = items[pos1];
                pos1++;
            }
            else
            {
                temp[spot] = items[pos2];
                pos2++;
            }

            spot++;
        }

        for (int i = start; i <= end; i++)
        {
            items[i] = temp[i];
        }
    }
}
