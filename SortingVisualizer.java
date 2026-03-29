
import java.util.*;

public class SortingVisualizer {

    static void printArray(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    static void bubbleSort(int[] arr) throws Exception {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
                printArray(arr);
                Thread.sleep(100);
            }
        }
    }

    static void selectionSort(int[] arr) throws Exception {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
                printArray(arr);
                Thread.sleep(100);
            }
            int temp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = temp;
            printArray(arr);
            Thread.sleep(100);
        }
    }

    static void merge(int[] arr, int l, int m, int r) throws Exception {
        int n1 = m - l + 1;
        int n2 = r - m;

        int[] left = new int[n1];
        int[] right = new int[n2];

        for (int i = 0; i < n1; i++)
            left[i] = arr[l + i];
        for (int j = 0; j < n2; j++)
            right[j] = arr[m + 1 + j];

        int i = 0, j = 0, k = l;

        while (i < n1 && j < n2) {
            if (left[i] <= right[j]) {
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
            }
            printArray(arr);
            Thread.sleep(100);
        }

        while (i < n1) {
            arr[k++] = left[i++];
            printArray(arr);
            Thread.sleep(100);
        }

        while (j < n2) {
            arr[k++] = right[j++];
            printArray(arr);
            Thread.sleep(100);
        }
    }

    static void mergeSort(int[] arr, int l, int r) throws Exception {
        if (l < r) {
            int m = (l + r) / 2;
            mergeSort(arr, l, m);
            mergeSort(arr, m + 1, r);
            merge(arr, l, m, r);
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        Random rand = new Random();

        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextInt(100);
        }

        System.out.println("Original Array:");
        printArray(arr);

        System.out.println("Choose Algorithm:");
        System.out.println("1. Bubble Sort");
        System.out.println("2. Selection Sort");
        System.out.println("3. Merge Sort");

        int choice = sc.nextInt();

        if (choice == 1) {
            bubbleSort(arr);
        } else if (choice == 2) {
            selectionSort(arr);
        } else if (choice == 3) {
            mergeSort(arr, 0, arr.length - 1);
        }

        System.out.println("Sorted Array:");
        printArray(arr);
    }
}