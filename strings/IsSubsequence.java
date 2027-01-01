// LeetCode 392: Is Subsequence (Easy)
// Approach: two pointers, move through t and advance s pointer on each match
// Time: O(n), n = t.length() | Space: O(1)
class Solution {
    public boolean isSubsequence(String s, String t) {

        int i = 0;
        int j = 0;

        while (i < s.length() && j < t.length()) {

            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }

            j++;
        }

        return i == s.length();
    }
}
