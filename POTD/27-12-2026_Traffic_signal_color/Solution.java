/**
 * LeetCode - Traffic Signal Color
 * Date: 27-12-2026
 *
 * Approach: Direct condition checks
 * - timer == 0        -> "Green"
 * - timer == 30       -> "Orange"
 * - 30 < timer <= 90  -> "Red"
 * - anything else     -> "Invalid"
 *
 * Time: O(1) | Space: O(1)
 */
class Solution {
    public String trafficSignal(int timer) {
        if (timer == 0 ) return "Green";
        else if ( timer == 30) return "Orange";
        else if ( timer <= 90 && timer > 30 ) return "Red";
        else return "Invalid";
    }
}
