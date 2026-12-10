/*
Problem: Minimum Average Difference (LeetCode 2256)
Category: Arrays & Hashing / Prefix Sums
Difficulty: Medium

Description:
You are given a 0-indexed integer array nums of length n.
The average difference of the index i is the absolute difference between the average of the first i + 1 elements of nums and the average of the last n - i - 1 elements. Both averages should be rounded down to the nearest integer.
Return the index with the minimum average difference. If there are multiple such indices, return the smallest one.
Note: The average of 0 elements is considered to be 0.

Approach:
Running Prefix & Suffix Sum Scan:
1. Compute `totalSum` of all elements using `long` to prevent 32-bit integer overflow.
2. Maintain `leftSum` (prefix sum up to index `i`) and `rightSum = totalSum - leftSum`.
3. For each split index `i` from `0` to `n - 1`:
   - `leftAvg = leftSum / (i + 1)`
   - `rightAvg = (i == n - 1) ? 0 : rightSum / (n - i - 1)`
   - Compute `absDiff = Math.abs(leftAvg - rightAvg)`.
   - Update `minDiff` and `resultIndex` strictly on `<` to preserve the smallest index on ties.

Time Complexity: O(n) where n is the length of nums
Space Complexity: O(1) constant auxiliary space
*/

class MinimumAverageDifference 
{
    public static int minimumAverageDifference(int[] nums) 
    {
        long totalSum = 0;

        for (int num : nums) 
        {
            totalSum += num;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int resultIndex = -1;

        for (int i = 0; i < nums.length; i++) 
        {
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;

            long leftAvg = leftSum / (i + 1);
            long rightAvg = (i == nums.length - 1) ? 0 : rightSum / (nums.length - i - 1);

            long absDiff = Math.abs(leftAvg - rightAvg);

            if (absDiff < minDiff) 
            {
                minDiff = absDiff;
                resultIndex = i;
            }
        }

        return resultIndex;
    }

    public static void main(String[] args) 
    {
        int[] nums1 = {2, 5, 3, 9, 5, 3};
        System.out.println("Output 1: " + minimumAverageDifference(nums1)); // Expected: 3

        int[] nums2 = {0};
        System.out.println("Output 2: " + minimumAverageDifference(nums2)); // Expected: 0
    }
}
