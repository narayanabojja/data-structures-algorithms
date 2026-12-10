package stack;
/**
 * You are given a string s consisting only of uppercase English letters.
 * You can apply some operations to this string where, in one operation, you can remove any occurrence of one of the substrings "AB" or "CD" from s.
 * Return the minimum possible length of the resulting string that you can obtain.
 * https://leetcode.com/problems/minimum-string-length-after-removing-substrings/description/
 */
class MinLength {
    /**
     * Returns the minimum length of the string after removing all occurrences of "AB" and "CD" substrings.
     * @return the minimum length of the string after removals
     * Time Complexity: O(n), where n is the length of the string s
     * Space Complexity: O(n), where n is the length of the string s
     */
    public void minLength() {
        String s = "ABFCACDB"; // Example input string
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            sb.append(c);
            int len = sb.length();
            if (len >= 2 && sb.charAt(len - 1) == 'B' && sb.charAt(len - 2) == 'A') {
                sb.delete(len - 2, len);
            } else if (len >= 2 && sb.charAt(len - 1) == 'D' && sb.charAt(len - 2) == 'C') {
                sb.delete(len - 2, len);
            }
        }
        IO.println("Minimum length of the string after removals: " + sb.length()); // Output: 2
    }
    public static void main(String[] args) {
        MinLength minLength = new MinLength();
        minLength.minLength();
    }
}



