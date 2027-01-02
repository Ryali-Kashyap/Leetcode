/**
 * LeetCode 278 - First Bad Version
 * Date: 01-01-2027
 *
 * Approach: Binary search
 * - Versions are good up to a point, then all bad.
 * - If mid is bad, search the left half (right = mid - 1).
 * - Otherwise, search the right half (left = mid + 1).
 * - When the loop ends, left is the first bad version.
 * - left + (right - left) / 2 avoids integer overflow.
 *
 * Time: O(log n) | Space: O(1)
 */

/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left = 1;
        int right = n;
        while ( left <= right){
            int mid = left + (right-left)/2;
            if (isBadVersion(mid)) right = mid - 1;
            else left = mid + 1;
        }
        
        return left;
    }
}
