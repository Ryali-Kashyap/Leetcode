/**
 * LeetCode 1791 - Find Center of Star Graph
 * Date: 31-12-2026
 *
 * Approach: HashSet of visited nodes
 * - The center of a star graph appears in every edge.
 * - Go through the edges and remember each node seen.
 * - The first node seen again is the center.
 * - For a valid star graph, this happens at the second edge.
 *
 * Time: O(1) | Space: O(1)   (only the first two edges are read)
 */
class Solution {
    public int findCenter(int[][] a) {
        Set<Integer> set = new HashSet<>();
        for (int i=0;i<a.length;i++) {
            if ( set.contains(a[i][0]) ) return a[i][0];
            if ( set.contains(a[i][1]) ) return a[i][1];

            set.add(a[i][0]);
            set.add(a[i][1]);
        }

        return 0;
    }
}
