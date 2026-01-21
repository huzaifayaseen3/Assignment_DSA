import java.util.Scanner;
import java.util.Arrays;

public class Binary_Search {

    // Iterative Binary Search
    public int binarySearchIterative(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (target < arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }

    // Recursive Binary Search
    public boolean binarySearchRecursive(int[] arr, int target, int start, int end) {
        if (start > end) return false;

        int mid = start + (end - start) / 2;

        if (arr[mid] == target) return true;
        else if (target < arr[mid])
            return binarySearchRecursive(arr, target, start, mid - 1);
        else
            return binarySearchRecursive(arr, target, mid + 1, end);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Binary_Search bs = new Binary_Search();

        System.out.print("Enter number of elements: ");
        int size = scanner.nextInt();

        int[] arr = new int[size];
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) arr[i] = scanner.nextInt();

        Arrays.sort(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));

        System.out.print("Enter value to search: ");
        int target = scanner.nextInt();

        System.out.println("1. Iterative Search");
        System.out.println("2. Recursive Search");
        int choice = scanner.nextInt();

        if (choice == 1) {
            int result = bs.binarySearchIterative(arr, target);
            System.out.println(result != -1 ? "Found at index " + result : "Not found");
        } else {
            boolean found = bs.binarySearchRecursive(arr, target, 0, arr.length - 1);
            System.out.println(found ? "Found!" : "Not found");
        }
    }
}


