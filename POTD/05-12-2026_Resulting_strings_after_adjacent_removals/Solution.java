/**
 * LeetCode POTD - 2026-12-05
 * Approach: Stack (StringBuilder)
 * Time: O(n) | Space: O(n)
 */
class Solution {
    
    public String resultingString(String s) {
        
        StringBuilder sb = new StringBuilder();
        
        for(char i:s.toCharArray()) {
            
            if (sb.length() > 0) {
                
                char t = sb.charAt(sb.length()-1);
                int diff = Math.abs(t-i);
                
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }
                
            }
            
            sb.append(i);
            
        }
        return sb.toString();
    }
}