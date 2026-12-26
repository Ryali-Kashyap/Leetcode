/**
 * LeetCode - Toggle Light Bulbs
 * Date: 26-12-2026
 *
 * Approach: Boolean array as on/off states
 * - All bulbs start off.
 * - Each number in the list flips that bulb's state.
 * - Scan the array in order and collect the bulbs that are on,
 *   so the result is already sorted.
 *
 * Time: O(n) | Space: O(1)   (array size fixed at 101; output excluded)
 */
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] arr = new boolean[101];
        for(int i : bulbs) { 
            arr[i] = !arr[i];
        }
        List<Integer> r = new ArrayList<>();
        for(int i=0;i<=100;i++) {
            if (arr[i]) r.add(i);
        }

        return r;

    }
}
