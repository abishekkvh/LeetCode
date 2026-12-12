/*
Problem: Maximum Product of Three Numbers (LeetCode 628)
Category: Greedy
Difficulty: Easy

Description:
Given an integer array nums, find three numbers whose product is maximum and return the maximum product.

Approach:
Greedy Single-Pass Extremal Tracking:
1. To maximize the product of three numbers, only two candidate combinations exist:
   - The product of the three largest numbers: `max1 * max2 * max3`
   - The product of the two smallest (most negative) numbers and the largest positive number: `min1 * min2 * max1`
2. Perform a single linear scan tracking `max1 >= max2 >= max3` and `min1 <= min2`.
3. Return `Math.max(max1 * max2 * max3, min1 * min2 * max1)`.

Time Complexity: O(n) where n is the length of nums (single pass without sorting)
Space Complexity: O(1) constant auxiliary memory
*/

class MaximumProductOfThreeNumbers 
{
    public static int maximumProduct(int[] nums) 
    {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int max3 = Integer.MIN_VALUE;

        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;

        for (int num : nums) 
        {
            if (num > max1) 
            {
                max3 = max2;
                max2 = max1;
                max1 = num;
            } 
            else if (num > max2) 
            {
                max3 = max2;
                max2 = num;
            } 
            else if (num > max3) 
            {
                max3 = num;
            }

            if (num < min1) 
            {
                min2 = min1;
                min1 = num;
            } 
            else if (num < min2) 
            {
                min2 = num;
            }
        }

        return Math.max(max1 * max2 * max3, min1 * min2 * max1);
    }

    public static void main(String[] args) 
    {
        int[] nums1 = {1, 2, -3};
        System.out.println("Output 1: " + maximumProduct(nums1)); // Expected: -6

        int[] nums2 = {1, 2, 3, 4};
        System.out.println("Output 2: " + maximumProduct(nums2)); // Expected: 24

        int[] nums3 = {-100, -98, -1, 2, 3, 4};
        System.out.println("Output 3: " + maximumProduct(nums3)); // Expected: 39200
    }
}
