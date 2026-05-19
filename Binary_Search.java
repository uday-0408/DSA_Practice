
class BinarySearch {

    // Binary Search Function
    static int binarySearch(int arr[], int target) {
        int l = 0, r = arr.length - 1;

        while (l <= r) {
            int mid = l + (r - l) / 2; // Prevents overflow
            System.out.println("l: " + l + ", r: " + r + ", mid: " + mid);
            if (arr[mid] == target) {
                return mid; // Element found
            }
            if (arr[mid] < target) {
                l = mid + 1; // Search in right half
            } else {
                r = mid - 1; // Search in left half
            }
        }

        return -1; // Element not found
    }

    public static void main(String[] args) {
        int arr[] = {2, 3, 4, 10, 18, 20};
        int target = 20;

        int result = binarySearch(arr, target);

        if (result != -1) {
            System.out.println("Element found at index " + result);
        } else {
            System.out.println("Element not found");
        }
    }
}
