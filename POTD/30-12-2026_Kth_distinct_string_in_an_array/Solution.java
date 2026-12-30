/**
 * LeetCode 2053 - Kth Distinct String in an Array
 * Date: DD-12-2026
 *
 * Approach: HashMap frequency count
 * - First pass: count how often each string appears.
 * - Second pass: walk the array in order and decrement k for every
 *   string that appears exactly once.
 * - Return the string at which k reaches 0.
 * - If that never happens, return "".
 *
 * Time: O(n) average | Space: O(n)   (treating string length as constant)
 */
class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> map = new HashMap<>();

        for(int i=0;i<arr.length;i++) {
            if (map.containsKey(arr[i])) map.put(arr[i],map.get(arr[i])+1);
            else map.put(arr[i],1);
        }

        for(int i=0;i<arr.length;i++) {
            if (map.get(arr[i]) == 1) k--;
            if ( k == 0) return arr[i];
        }
        return "";
    }
}
