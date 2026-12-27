// LeetCode 151: Reverse Words in a String (Medium)
// Approach: split on spaces, append words from the end using StringBuilder
// Time: O(n) | Space: O(n)
class Solution {
    public String reverseWords(String s) {
        String[] words = s.trim().split("\\s+");
        StringBuilder result = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {
            result.append(words[i]);
            if (i > 0) result.append(' ');
        }
        return result.toString();
    }
}
