import java.util.*;

/**
 * LeetCode 2295 - Replace Elements in an Array
 * Date: 10-12-2026
 *
 * Approach: Two HashMaps (track each original value's final value)
 * - map:  original value -> its current (latest) value
 * - rmap: current value  -> the original value it came from
 * - For operation [a, b]:
 *     - If a is a current value of some original x (a is in rmap),
 *       update map[x] = b, then move the rmap entry from a to b.
 *     - Otherwise, a is an original value: map[a] = b, rmap[b] = a.
 * - Finally, one pass over nums to replace each value using map.
 *
 * Example: nums = [1,2], ops = [[1,3],[2,1],[3,2]]
 *   after op 1: map {1:3},       rmap {3:1}
 *   after op 2: map {1:3, 2:1},  rmap {3:1, 1:2}
 *   after op 3: map {1:2, 2:1},  rmap {1:2, 2:1}  -> result [2,1]
 *
 * Time: O(n + m) | Space: O(m)   (n = nums.length, m = operations.length)
 */
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        Map<Integer, Integer> map = new HashMap<>();
        Map<Integer, Integer> rmap = new HashMap<>();

        for (int[] i : operations) {
            // i[0] is already a replacement of some original value
            if (rmap.containsKey(i[0])) {
                map.replace(rmap.get(i[0]), i[1]);
                rmap.put(i[1], rmap.get(i[0]));
                rmap.remove(i[0]);
                continue;
            }
            // i[0] is an original value in nums
            map.put(i[0], i[1]);
            rmap.put(i[1], i[0]);
        }

        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i]))
                nums[i] = map.get(nums[i]);
        }
        return nums;
    }
}