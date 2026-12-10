package slidingwindow;

/**
 * Given an integer array and a number K, calculate the sum of the current element and the previous K-1 elements.
 * Time Complexity: O(N) Space Complexity: O(1)
 */
public class SlidingWindowSum {

    static void main() {

        int[] arr = {2, 4, 6, 8, 10};
        int k = 3;

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            if (i >= k) {
                sum -= arr[i - k];
            }

            System.out.print(sum+" ");
        }
    }
}
