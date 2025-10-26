package Sorting;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        // int[] numbers = { 6, 5, 8, 7, 11 };
        // int[] numbers = {6, 3, 0, -1, 4};
        // System.out.println("Smallest: " + Main.smallest(numbers));
        // System.out.println("Index of smalles number: " +
        // Main.indexOfSmallest(numbers));
        // System.out.println("");

        // test data for act number 3 - //index of the smallest value after a certain
        // value
        // indices: 0 1 2 3 4
        // int[] numbers = { -1, 6, 9, 8, 12 };
        // System.out.println(Main.indexOfSmallestFrom(numbers, 0));
        // System.out.println(Main.indexOfSmallestFrom(numbers, 1));
        // System.out.println(Main.indexOfSmallestFrom(numbers, 2));

        // test data swap numbers
        // int[] numbers = { 3, 2, 5, 4, 8 };

        // System.out.println(Arrays.toString(numbers));

        // Main.swap(numbers, 1, 0);
        // System.out.println(Arrays.toString(numbers));

        // Main.swap(numbers, 0, 3);
        // System.out.println(Arrays.toString(numbers));

        // test data for sorting array
        int[] numbers = { 8, 3, 7, 9, 1, 2, 4 };
        Main.sort(numbers);
    }

    // finding the smallest value
    public static int smallest(int[] array) {

        // assume that the smallest value is the first array
        int smallest = array[0];

        // loop through the array
        for (int i = 0; i < array.length; i++) {
            if (array[i] < smallest) {
                smallest = array[i];
            }
        }
        return smallest;
    }

    // get the index of the smallest value
    public static int indexOfSmallest(int[] array) {

        // assume that the smalles value is the first array
        int smallest = array[0];
        int smallestIndex = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] < smallest) {
                smallest = array[i];
                // return the smallest
                smallestIndex = i;
            }
        }
        return smallestIndex;

    }

    // index of the smallest value after a certain value
    public static int indexOfSmallestFrom(int[] table, int startIndex) {

        if (table == null || startIndex < 0 || startIndex >= table.length) {
            throw new IllegalArgumentException(
                    "Array cannot be null and startIndex must be within bounds.");
        }

        int minIndex = startIndex;

        // loop through the array
        for (int i = startIndex + 1; i < table.length; i++) {
            if (table[i] < table[minIndex]) {
                minIndex = i;
            }

        }
        return minIndex;
    }

    // swap indexes
    public static void swap(int[] array, int index1, int index2) {

        // put elements of index 1 to temp
        // index 1 to temp - temp now contains index1
        int temp = array[index1];

        // elements of index 1 will now be empty so put the data from index2 (done)
        // elements of index 2 to index1 since index 1 is empty
        array[index1] = array[index2];

        // data from temp to index2 (data from temp was actually index1)
        array[index2] = temp;

    }

    // sorting array
    public static void sort(int[] array) {

        // print initial state
        System.out.println(Arrays.toString(array));

        for (int i = 0; i < array.length; i++) {
            //   find the index of the smallest element from position i to the end
            int minIndex = indexOfSmallestFrom(array, i);

            // You find the index of the smallest element from i to the end → minIndex.
            // Then you swap the current element at position i with that smallest element.
            // swap the current element at i with the smallest element found
            // this moves the smallest value into its correct position
            
            // What happens step by step:
            // You find the smallest element from i to the end → that index is minIndex.
            // Then you swap the value at i with the value at minIndex.
            // This puts the smallest value at position i, moving it into its correct sorted
            // place.
            // swap(array, i, minIndex);

            swap(array, i, minIndex);

            // print array after each swap
            System.out.println(Arrays.toString(array));
        }
    }

}
