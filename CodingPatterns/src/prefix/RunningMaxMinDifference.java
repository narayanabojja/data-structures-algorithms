package prefix;

import java.util.Arrays;
/**
 * This class provides a method to calculate the running maximum and minimum difference
 * for an array of integers. The running difference at each index is defined as the
 * difference between the maximum and minimum values encountered in the array up to that index.
 * Time complexity: O(n), where n is the length of the input array. Space complexity: O(n) for the result array.
 */
public class RunningMaxMinDifference {
    public static int[] getRunningDifferences(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[0];
        }

        int n = arr.length;
        int[] result = new int[n];

        int min = arr[0];
        int max = arr[0];

        for (int i = 0; i < n; i++) {
            // Update running minimum and maximum
            if (arr[i] < min) {
                min = arr[i];
            }
            if (arr[i] > max) {
                max = arr[i];
            }

            // Calculate the difference up to the current index
            result[i] = max - min;
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {5, 2, 9, 1, 7};
        int[] differences = getRunningDifferences(nums);

        // Output: [0, 3, 7, 8, 8]
        System.out.println(Arrays.toString(differences));
    }
}

