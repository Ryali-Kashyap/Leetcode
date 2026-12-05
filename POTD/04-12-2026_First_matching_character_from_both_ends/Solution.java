/**
 * LeetCode POTD - 04-12-2026
 * Problem: First Matching Index (first i where s[i] == s[n - 1 - i])
 *
 * Approach: Two pointers
 * - i starts at the front, j at the back, moving toward each other.
 * - Return the first i where s[i] == s[j].
 * - If i meets j (odd length), the middle character matches itself.
 *
 * Time: O(n) | Space: O(1)
 */
class Solution {
    public int firstMatchingIndex(String s) {
        int i = 0;
        int n = s.length();
        int j = n - 1;

        while (i <= j) {
            // Mirror characters match, so i is the answer
            if (s.charAt(i) == s.charAt(j)) {
                return i;
            }
            i++;
            j--;
        }
        return -1; // No mirror pair matches
    }
}