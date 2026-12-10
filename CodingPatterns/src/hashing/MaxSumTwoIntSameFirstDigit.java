package hashing;

import java.util.HashMap;
import java.util.Map;

/**
 * There is an array A consisting of N integers. What is the maximum sum of two integers from A that have same first and last digit? If there are no two integers that same their first and last digits, the function should return ?1.
 * Approach: HashMap / Grouping
 * Time	O(N × D) ~~ O(N) Amortized	Traverse array and extract the first digit
 * Space	O(1)	At most 100 possible first/last digit combinations
 * Since the number of digits is bounded for Java integers, we can also express the time complexity as O(N).
 */
public class MaxSumTwoIntSameFirstDigit {
 static void main() {
    int[] array = {405, 45, 300, 300};
    MaxSumTwoIntSameFirstDigit solution = new MaxSumTwoIntSameFirstDigit();
    System.out.println("MaxSum: " + solution.maxSum(array));
}
    public int maxSum(int[] array) {
        int maxSum = -1;
        Map<Integer, int[]> map = new HashMap<>();
        for(int num: array) {
            int lastDigit = num % 10;
            int firstDigit = num;
            while(firstDigit > 0) {
                firstDigit /= 10;
            }
            int key = firstDigit * 10 + lastDigit;
            int [] pair = map.getOrDefault(key, new int[]{-1, -1});
            if(num > pair[0]) {
                pair[1] = pair[0];
                pair[0] = num;
            } else if(num > pair[1]) {
                pair[1] = num;
            }
            map.put(key, pair);
            if(pair[1] != -1) {
                maxSum = Math.max(maxSum, pair[0] + pair[1]);
            }
        }
        return maxSum;
    }
}
