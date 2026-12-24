// LeetCode 1431: Kids With the Greatest Number of Candies (Easy)
// Approach: find max, then check candies + extra >= max for each kid
// Time: O(n) | Space: O(1) extra
import java.util.*;

class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max = 0;
        for (int c : candies) {
            max = Math.max(max, c);
        }

        List<Boolean> result = new ArrayList<>(candies.length);
        for (int c : candies) {
            result.add(c + extraCandies >= max);
        }
        return result;
    }
}
