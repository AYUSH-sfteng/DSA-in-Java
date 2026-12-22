// LeetCode 1768: Merge Strings Alternately (Easy)
// Approach: two pointers (ek hi index i), dono strings se baari-baari char
// Time: O(m + n) | Space: O(m + n)

class Solution {
    public String mergeAlternately(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        StringBuilder result = new StringBuilder(m + n);

        for (int i = 0; i < Math.max(m, n); i++) {
            if (i < m) result.append(word1.charAt(i));
            if (i < n) result.append(word2.charAt(i));
        }
        return result.toString();
    }
}
