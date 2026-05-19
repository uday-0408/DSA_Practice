/**
 * Sorting Algorithms: Bubble, Selection, Insertion, Merge, Quick Sort
 * All algorithms sort arrays in ascending order
 */
public class Sorting_Algos {

    /** Formats array output as [ 1, 2, 3, 4 ] */
    public void printArr(int[] arr) {
        System.out.print("[ ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + ((i == arr.length - 1) ? " " : ", "));
        }
        System.out.print("]");
    }

    /**
     * BUBBLE SORT: Adjacent swapping approach
     * Repeatedly compares neighbors, largest element "bubbles" to end
     * Time: O(n²), Space: O(1)
     */
    public int[] bubble_sort(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            // Last i elements already in place
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }

    /**
     * SELECTION SORT: Find minimum and place at beginning
     * Each pass finds smallest remaining element and swaps to correct position
     * Time: O(n²), Space: O(1)
     */
    public int[] selection_sort(int[] arr) {
        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            min = arr[i];
            // Find minimum in remaining unsorted portion
            for (int j = i; j < arr.length; j++) {
                if (arr[j] < min) {
                    int temp = min;
                    min = arr[j];
                    arr[j] = temp;
                }
            }
            arr[i] = min;
        }
        return arr;
    }

    /**
     * INSERTION SORT: Insert each element into correct position
     * Like sorting cards in hand - pick card and place where it belongs
     * Time: O(n²) worst, O(n) best (sorted), Space: O(1)
     */
    public int[] insertion_sort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int target = arr[i + 1];
            // Shift larger elements right until correct position found
            while (i >= 0 && arr[i] > target) {
                arr[i + 1] = arr[i];
                i--;
            }
            arr[i + 1] = target;
        }
        return arr;
    }

    /**
     * MERGE SORT: Divide and conquer approach
     * Recursively split array, then merge sorted halves
     * Time: O(n log n), Space: O(n)
     */
    static class merge_sort {
        
        /** Recursively divide array into smaller subarrays */
        public void divide(int[] arr, int si, int ei) {
            if (si >= ei) return;
            
            int mid = si + (ei - si) / 2; // Prevents overflow
            divide(arr, si, mid);
            divide(arr, mid + 1, ei);
            conquer(arr, si, mid, ei);
        }

        /** Merge two sorted subarrays into one */
        public void conquer(int[] arr, int si, int mid, int ei) {
            int[] merged = new int[ei - si + 1];
            int idx1 = si, idx2 = mid + 1, x = 0;
            
            // Merge while both subarrays have elements
            while (idx1 <= mid && idx2 <= ei) {
                if (arr[idx1] <= arr[idx2]) {
                    merged[x++] = arr[idx1++];
                } else {
                    merged[x++] = arr[idx2++];
                }
            }
            
            // Copy remaining elements
            while (idx1 <= mid) merged[x++] = arr[idx1++];
            while (idx2 <= ei) merged[x++] = arr[idx2++];
            
            // Copy back to original array
            for (int i = 0, j = si; i < merged.length; i++, j++) {
                arr[j] = merged[i];
            }
        }

        /** Entry point for merge sort */
        public void sortArray(int[] arr) {
            divide(arr, 0, arr.length - 1);
            new Sorting_Algos().printArr(arr);
        }
    }

    /**
     * QUICK SORT: Partition-based divide and conquer
     * Chooses pivot, partitions around it, sorts recursively
     * Time: O(n log n) average, O(n²) worst, Space: O(log n)
     */
    static class quick_sort {

        /** Partitions array around pivot (last element) */
        public static int partition(int[] arr, int low, int high) {
            int pivot = arr[high];
            int i = low - 1; // Index of smaller element
            
            for (int j = low; j < high; j++) {
                if (arr[j] < pivot) {
                    i++;
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
            // Place pivot in correct position
            int temp = arr[i + 1];
            arr[i + 1] = arr[high];
            arr[high] = temp;
            return i + 1;
        }

        /** Recursively sorts array using quick sort algorithm */
        public static void quickSort(int[] arr, int low, int high) {
            if (low >= high) return;
            
            int pivot_idx = partition(arr, low, high);
            quickSort(arr, low, pivot_idx - 1);  // Sort left of pivot
            quickSort(arr, pivot_idx + 1, high); // Sort right of pivot
        }
    }
    /** Test runner for sorting algorithms */
    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 90, 45, 12, 3, 6, 2, 1};
        Sorting_Algos s = new Sorting_Algos();

        // Uncomment to test different algorithms:
        // s.printArr(s.bubble_sort(arr.clone()));
        // s.printArr(s.selection_sort(arr.clone()));
        // s.printArr(s.insertion_sort(arr.clone()));
        // new merge_sort().sortArray(arr.clone());
        
        quick_sort.quickSort(arr, 0, arr.length - 1);
        s.printArr(arr);
    }
}
