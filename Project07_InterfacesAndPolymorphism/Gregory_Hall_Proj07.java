
/*
Program name: Project_07 (Chapter 7 - Single Dimensional Arrays)
Author: Gregory Hall
Date created: 03-28-2025
Program description: This program generates a random array then utilizes linear search to search the array and selection sort to sort the array.
Part II: (Game: locker puzzle) A school has 100 lockers and 100 students. All lockers are closed on the first day of school. As the students enter, the first student, denoted as S1, opens every locker. Then the second student, S2, begins with the second locker, denoted as L2, and closes every other locker. Student S3 begins with locker L3 and changes every third locker (closes it if it was open and opens it if it was closed). Student S4 begins with locker L4 and changes every fourth locker. Student S5 starts with L5 and changes every fifth locker, and so on, until student S100 changes L100.
 */
import java.util.Scanner;

public class Gregory_Hall_Proj07 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Test array creation filled with random numbers
        int[] numbers = new int[25];
        String response;

        do {
            System.out.print("The array items are:\n");
            initializeArray(numbers);

            // Test Linear Search with a key
            int key = 10;
            int index = linearSearch(numbers, key);
            if (index == -1) {
                System.out.println("Key " + key + " is not found in the array.");
            } else {
                System.out.println("Key " + key + " is found in the array at index " + index + ".");
            }
            key = 65;
            index = linearSearch(numbers, key);
            if (index == -1) {
                System.out.println("Key " + key + " is not found in the array.");
            } else {
                System.out.println("Key " + key + " is found in the array at index " + index + ".");
            }

            // Print new line
            System.out.println();

            // Test Select Sort
            System.out.print("The sorted array in ascending order is:\n");
            selectSort(numbers);

            System.out.println(
                    "The range is " + numbers[numbers.length - 1] + " - " + numbers[0] + " = " + range(numbers));
            System.out.println("The largest number in the array is: " + largest(numbers));
            System.out.println("The smallest number in the array is: " + smallest(numbers));
            System.out.println("The average value of all elements in the array is: " + average(numbers));

            // Part II
            // Programming Exercise 7.23 (Game: Locker puzzle)

            System.out.println("\nThe Game: Locker Puzzle:");

            boolean lockers[] = new boolean[100];

            for (int i = 0; i < lockers.length; i++) {
                for (int j = 0; j < lockers.length; j++) {
                    if ((j + 1) % (i + 1) == 0) {
                        if (lockers[j]) {
                            lockers[j] = false;
                        } else {
                            lockers[j] = true;
                        }
                    }
                }
            }

            for (int i = 0; i < lockers.length; i++) {
                if (lockers[i] == true) {
                    System.out.println("Locker " + (i + 1) + " is open");
                }
            }

            do {
                System.out.print("\nDo it again? (Y/N): ");
                response = input.next();
            } while (!response.equalsIgnoreCase("Y") && !(response.equalsIgnoreCase("N")));

            System.out.println();
        } while (response.equalsIgnoreCase("Y"));

        System.out.println("Good-bye!");

    } // **********End of main method********

    // assign 25 elements in an array with random numbers between 1 and 100,
    // inclusive
    public static void initializeArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = (int) (Math.random() * 100) + 1;
        }
        printArray(arr);
    }

    // return the index of the first occurrence of a key in arr
    // if the key is not found in arr, return a -1
    // Declare the key variable in your program statements
    public static int linearSearch(int arr[], int key) {
        int indexAt = 0;
        boolean isFound = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                indexAt = i;
                isFound = true;
            }
        }

        if (isFound) {
            return indexAt;
        } else {
            return -1;
        }
    }

    // sort the arr from least to largest by using the select sort algorithm
    public static void selectSort(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) {
            int currentMin = arr[i];
            int currentMinIndex = i;

            for (int j = i + 1; j < arr.length; j++) {
                if (currentMin > arr[j]) {
                    currentMin = arr[j];
                    currentMinIndex = j;
                }
            }

            if (currentMinIndex != i) {
                arr[currentMinIndex] = arr[i];
                arr[i] = currentMin;
            }
        }
        printArray(arr);
    }

    // print out all array elements (5) elements per line
    public static void printArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("%-4d", arr[i]);
            if ((i + 1) % 5 == 0) {
                // After 5 elements are printed insert a new line after
                System.out.println();
            }
        }
        // Print new line
        System.out.println();
    }

    // find the range of all array elements
    // the range is defined as the difference between the largest and smallest
    // elements
    public static int range(int arr[]) {
        // return (arr[arr.length-1] - arr[0]);
        return (largest(arr) - smallest(arr));
    }

    // find the largest element in array
    public static int largest(int arr[]) {
        int largestValue = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largestValue) {
                largestValue = arr[i];
            }
        }

        return largestValue;
    }

    // find the smallest element in array
    public static int smallest(int arr[]) {
        int smallestValue = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < smallestValue) {
                smallestValue = arr[i];
            }
        }

        return smallestValue;
    }

    // find the average value of all elements in array (arr)
    public static double average(int arr[]) {
        double sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        return (sum / (double) arr.length);
    }

}