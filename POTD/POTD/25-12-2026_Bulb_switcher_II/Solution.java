/**
 * LeetCode 672 - Bulb Switcher II
 * Date: 25-12-2026
 *
 * Approach: Case analysis
 * - Pressing a button twice cancels out, and order doesn't matter,
 *   so only a few distinct bulb states are possible.
 * - No presses (or no bulbs): 1 state.
 * - One bulb: 2 states.
 * - Two bulbs: 3 states with one press, otherwise 4.
 * - Three or more bulbs: 4 states with one press, 7 with two,
 *   and 8 with three or more.
 *
 * Time: O(1) | Space: O(1)
 */
class Solution {
    public int flipLights(int n, int m) {
        if (m == 0 || n == 0) return 1;
        if (n == 1) return 2;
        if (n == 2) return m == 1 ? 3 : 4;
        if (m == 1) return 4;
        return m == 2 ? 7 : 8;
    }
}
