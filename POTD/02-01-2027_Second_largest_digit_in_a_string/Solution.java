/**
 * LeetCode 1796 - Second Largest Digit in a String
 * Date: 02-01-2027
 *
 * Approach: Single pass tracking the top two digits
 * - Skip every character that isn't a digit.
 * - If a digit beats first, the old first becomes second.
 * - Otherwise, if it lies between second and first, update second.
 * - If there is no second distinct digit, return -1.
 *
 * Example: s = "dfa12321afd" -> result 2
 *
 * Time: O(n) | Space: O(n)   (toCharArray copies the string)
 */
class Solution {
    public int secondHighest(String s) {
        int first = - 1;
        int second = -1;

        for( char ch : s.toCharArray() ) {
            if ( ch >= '0' && ch<= '9' ) {
                int digit = ch - '0';

                if ( digit > first ) {
                    second = first;
                    first = digit;
                }

                else if ( digit > second && digit < first ) {
                    second = digit;
                }
            }
        }

        return second;
    }
}
