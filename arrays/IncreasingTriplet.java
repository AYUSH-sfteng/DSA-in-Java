// LeetCode 334: Increasing Triplet Subsequence (Medium)
// Approach: greedy, track smallest (first) and next smallest (second)
// Time: O(n) | Space: O(1)
class Solution {
    public boolean increasingTriplet(int[] nums) {

        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] <= first) {
                first = nums[i];
            }
            else if (nums[i] <= second) {
                second = nums[i];
            }
            else {
                return true;
            }
        }

        return false;
    }
}
