package unit04;

import java.util.Arrays;

/**
 * P02 - Lab experiment 3 (arrays): searching, sorting and other common array operations,
 * written by hand and with java.util.Arrays.
 *
 * @author sandeeprsuthar
 */
public class P02_ArrayAlgorithms {

    public static void main(String[] args) {
        int[] data = {42, 17, 8, 99, 23, 4, 56, 17};
        System.out.println("Data: " + Arrays.toString(data));

        System.out.println("Linear search for 23 -> index " + linearSearch(data, 23));

        int[] bubble = data.clone();
        int passes = bubbleSort(bubble);
        System.out.println("Bubble sort    -> " + Arrays.toString(bubble) + " (" + passes + " passes)");

        int[] selection = data.clone();
        selectionSort(selection);
        System.out.println("Selection sort -> " + Arrays.toString(selection));

        int[] insertion = data.clone();
        insertionSort(insertion);
        System.out.println("Insertion sort -> " + Arrays.toString(insertion));

        System.out.println("Binary search (needs sorted data) for 56 -> index " + binarySearch(bubble, 56));

        int[] rev = data.clone();
        for (int i = 0, j = rev.length - 1; i < j; i++, j--) { int t = rev[i]; rev[i] = rev[j]; rev[j] = t; }
        System.out.println("Reversed       -> " + Arrays.toString(rev));

        int k = 3;
        int[] rotated = new int[data.length];
        for (int i = 0; i < data.length; i++) rotated[(i + k) % data.length] = data[i];
        System.out.println("Rotated right 3-> " + Arrays.toString(rotated));

        int secondLargest = Integer.MIN_VALUE, largest = Integer.MIN_VALUE;
        for (int v : data) {
            if (v > largest) { secondLargest = largest; largest = v; }
            else if (v > secondLargest && v != largest) secondLargest = v;
        }
        System.out.println("Largest " + largest + ", second largest " + secondLargest);

        int[] unique = Arrays.stream(data).distinct().toArray();
        System.out.println("Without duplicates -> " + Arrays.toString(unique));

        System.out.println("\njava.util.Arrays helpers");
        int[] copy = Arrays.copyOf(data, 10);               // longer copy is padded with 0
        System.out.println("  copyOf(data, 10)        = " + Arrays.toString(copy));
        System.out.println("  copyOfRange(data, 2, 5) = " + Arrays.toString(Arrays.copyOfRange(data, 2, 5)));
        int[] sorted = data.clone();
        Arrays.sort(sorted);
        System.out.println("  sort                    = " + Arrays.toString(sorted));
        System.out.println("  binarySearch(sorted, 99) = " + Arrays.binarySearch(sorted, 99));
        int[] filled = new int[5];
        Arrays.fill(filled, 7);
        System.out.println("  fill(arr, 7)            = " + Arrays.toString(filled));
        System.out.println("  equals(data, data.clone()) = " + Arrays.equals(data, data.clone()));
        String[] names = {"Zara", "amit", "Bhavna", "chirag"};
        Arrays.sort(names, String.CASE_INSENSITIVE_ORDER);
        System.out.println("  sort names ignoring case = " + Arrays.toString(names));
    }

    static int linearSearch(int[] a, int key) {
        for (int i = 0; i < a.length; i++) if (a[i] == key) return i;
        return -1;
    }

    static int binarySearch(int[] a, int key) {
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;
            if (a[mid] == key) return mid;
            if (a[mid] < key) lo = mid + 1; else hi = mid - 1;
        }
        return -1;
    }

    static int bubbleSort(int[] a) {
        int passes = 0;
        for (int i = 0; i < a.length - 1; i++) {
            boolean swapped = false;
            passes++;
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j] > a[j + 1]) { int t = a[j]; a[j] = a[j + 1]; a[j + 1] = t; swapped = true; }
            }
            if (!swapped) break;                        // already sorted: stop early
        }
        return passes;
    }

    static void selectionSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < a.length; j++) if (a[j] < a[minIdx]) minIdx = j;
            int t = a[i]; a[i] = a[minIdx]; a[minIdx] = t;
        }
    }

    static void insertionSort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int key = a[i], j = i - 1;
            while (j >= 0 && a[j] > key) { a[j + 1] = a[j]; j--; }
            a[j + 1] = key;
        }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit04.P02_ArrayAlgorithms
--------------------------------------------------------------------------------
Data: [42, 17, 8, 99, 23, 4, 56, 17]
Linear search for 23 -> index 4
Bubble sort    -> [4, 8, 17, 17, 23, 42, 56, 99] (6 passes)
Selection sort -> [4, 8, 17, 17, 23, 42, 56, 99]
Insertion sort -> [4, 8, 17, 17, 23, 42, 56, 99]
Binary search (needs sorted data) for 56 -> index 6
Reversed       -> [17, 56, 4, 23, 99, 8, 17, 42]
Rotated right 3-> [4, 56, 17, 42, 17, 8, 99, 23]
Largest 99, second largest 56
Without duplicates -> [42, 17, 8, 99, 23, 4, 56]

java.util.Arrays helpers
  copyOf(data, 10)        = [42, 17, 8, 99, 23, 4, 56, 17, 0, 0]
  copyOfRange(data, 2, 5) = [8, 99, 23]
  sort                    = [4, 8, 17, 17, 23, 42, 56, 99]
  binarySearch(sorted, 99) = 7
  fill(arr, 7)            = [7, 7, 7, 7, 7]
  equals(data, data.clone()) = true
  sort names ignoring case = [amit, Bhavna, chirag, Zara]
*/
