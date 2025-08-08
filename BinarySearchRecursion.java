import java.util.*;

public class BinarySearchRecursion {

    static int BinarySearch(int array[], int low, int high, int key) {
        if (high < low) {
            return -1;
        }
        int mid = (high + low) / 2;
        if (array[mid] == key) {
            return mid;
        } else if (key < array[mid]) {
            return BinarySearch(array, low, mid - 1, key);
        }

        return BinarySearch(array, mid + 1, high, key);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int array[] = new int[n];
        System.out.println("Enter the elements in array:");
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }
        Arrays.sort(array);

        System.out.print("Enter the elements to search:");
        int key = sc.nextInt();
        int result = BinarySearch(array, 0, n - 1, key);
        if (result == -1) {
            System.out.println("Element is not present");
        } else {
            System.out.println("Element is present at index " + result);
        }
        sc.close();
    }

}
