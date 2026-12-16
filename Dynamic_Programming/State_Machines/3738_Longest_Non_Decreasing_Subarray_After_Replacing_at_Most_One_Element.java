/*
Problem: Longest Non-Decreasing Subarray After Replacing at Most One Element (LeetCode 3738)
Category: Dynamic Programming / State Machines
Difficulty: Medium

Description:
You are given an integer array nums. You are allowed to replace at most one element in the array with any integer value.
Return the length of the longest contiguous non-decreasing subarray that can be obtained after performing at most one replacement.

Approach:
Rolling O(1)-Space DP State Machine:
Track the longest non-decreasing subarray ending at index i across two states:
1. `noEdit`: longest non-decreasing subarray ending at `i` using 0 replacements.
2. `oneEdit`: longest non-decreasing subarray ending at `i` using at most 1 replacement.
3. Also track `prevNoEdit` (the `noEdit` length ending at `i - 2`) to bridge segments when replacing `nums[i - 1]`.
4. Transition at index `i`:
   - `nextNoEdit = (nums[i] >= nums[i - 1]) ? noEdit + 1 : 1`
   - `nextOneEdit = (nums[i] >= nums[i - 1]) ? oneEdit + 1 : 2` (replacing `nums[i - 1]` to match `nums[i]` starts a run of 2)
   - Bridge Case: if `i >= 2 && nums[i] >= nums[i - 2]`, replacing `nums[i - 1]` merges the run ending at `i - 2` with `[nums[i - 1], nums[i]]` -> `nextOneEdit = Math.max(nextOneEdit, prevNoEdit + 2)`.
   - Also consider replacing `nums[i]` itself to extend `noEdit` by 1 (`noEdit + 1`).
5. Update `ans`, roll `prevNoEdit = noEdit`, `noEdit = nextNoEdit`, `oneEdit = nextOneEdit`, and return `ans`.

Time Complexity: O(n) where n is the length of nums
Space Complexity: O(1) constant auxiliary memory
*/

class LongestNonDecreasingSubarrayAfterOneReplacement 
{
    public static int longestSubarray(int[] nums) 
    {
        int n = nums.length;
        if (n <= 2) 
        {
            return n;
        }

        int noEdit = 1;
        int oneEdit = 1;
        int prevNoEdit = 1;
        int ans = 1;

        for (int i = 1; i < n; i++) 
        {
            int nextNoEdit = (nums[i] >= nums[i - 1]) ? noEdit + 1 : 1;
            int nextOneEdit = (nums[i] >= nums[i - 1]) ? oneEdit + 1 : 2;

            if (i >= 2 && nums[i] >= nums[i - 2]) 
            {
                nextOneEdit = Math.max(nextOneEdit, prevNoEdit + 2);
            }

            ans = Math.max(ans, Math.max(nextNoEdit, Math.max(nextOneEdit, noEdit + 1)));

            prevNoEdit = noEdit;
            noEdit = nextNoEdit;
            oneEdit = nextOneEdit;
        }

        return ans;
    }

    public static void main(String[] args) 
    {
        int[] nums1 = {1, 2, 3, 10, 4, 5};
        System.out.println("Output 1: " + longestSubarray(nums1)); // Expected: 6

        int[] nums2 = {2, 2, 2, 2, 2};
        System.out.println("Output 2: " + longestSubarray(nums2)); // Expected: 5

        int[] nums3 = {5, 4, 3, 2, 1};
        System.out.println("Output 3: " + longestSubarray(nums3)); // Expected: 2
    }
}
