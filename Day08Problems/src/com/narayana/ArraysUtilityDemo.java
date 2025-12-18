package com.narayana;
import java.util.Arrays;

public class ArraysUtilityDemo {
    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 1, 9};

        Arrays.sort(arr);
        System.out.println("Sorted Array: " + Arrays.toString(arr));

        int index = Arrays.binarySearch(arr, 8);
        System.out.println("Index of 8: " + index);

        int[] arr2 = {5, 3, 8, 1, 9};
        System.out.println("Arrays Equal? " + Arrays.equals(arr, arr2));

        System.out.println("Array as String: " + Arrays.toString(arr));
    }
}
