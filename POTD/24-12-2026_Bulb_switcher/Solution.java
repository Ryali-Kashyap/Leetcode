/**
 * LeetCode 319 - Bulb Switcher
 * Date: 24-12-2026
 *
 * Approach: Count perfect squares
 * - Bulb k is toggled once for every divisor of k.
 * - Divisors come in pairs, so only perfect squares have an odd count
 *   and stay on.
 * - The answer is the number of perfect squares <= n, i.e. floor(sqrt(n)).
 * - Loop until i*i exceeds n, then return i - 1.
 *
 *
 * Time: O(sqrt(n)) | Space: O(1)
 */
class Solution {
    public int bulbSwitch(int n) {
        int i = 0;
        while ( i*i <= n) i++;
        return i-1;
    }
}
