// LeetCode 1071: Greatest Common Divisor of Strings (Easy)
// Approach: try prefix lengths from largest; length must divide both strings
// Time: O(min(m,n) + d*(m+n)), d = common divisors | Space: O(m+n)
class Solution {
    public String gcdOfStrings(String str1, String str2) {
        int min = Math.min(str1.length(), str2.length());

        for (int i = min; i >= 1; i--) {
            if (str1.length() % i == 0 && str2.length() % i == 0) {
                String sub = str1.substring(0, i);
                if (str1.replace(sub, "").isEmpty() && str2.replace(sub, "").isEmpty()) {
                    return sub;
                }
            }
        }
        return "";
    }
}
