// Problem: Two Sum (LeetCode 1) | https://leetcode.com/problems/two-sum/
// Approach: HashMap, one pass | Time: O(n) | Space: O(n)
// Idea: for each number, check if (target - num) was seen earlier; if not, store num with its index.
// Brute force version: arrays/TwoSum.java

import java.util.HashMap;

class Solution {
    public int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            map.put(nums[i], i);
        }

        return new int[]{};
    }
}
