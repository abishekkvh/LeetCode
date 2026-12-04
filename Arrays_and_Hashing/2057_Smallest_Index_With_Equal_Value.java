/*
Problem: Smallest Index With Equal Value (LeetCode 2057)
Category: Arrays & Hashing / Linear Scan
Difficulty: Easy

Description:
Given a 0-indexed integer array nums, return the smallest index i of nums such that i mod 10 == nums[i], or -1 if such index does not exist.
x mod y denotes the remainder when x is divided by y.

Approach:
Single-Pass Linear Scan:
1. Iterate through the array from index `i = 0` to `nums.length - 1` in strictly ascending order.
2. For each index `i`, check whether `i % 10 == nums[i]`.
3. Because we scan from left to right, the first matching index found is guaranteed to be the smallest -> return `i` immediately.
4. If the loop completes without a match, return `-1`.

Time Complexity: O(n) where n is the length of nums
Space Complexity: O(1) constant auxiliary space
*/

class SmallestIndexWithEqualValue 
{
    public static int smallestEqual(int[] nums) 
    {
        for (int i = 0; i < nums.length; i++) 
        {
            if (i % 10 == nums[i]) 
            {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) 
    {
        int[] nums1 = {0, 1, 2};
        System.out.println("Output 1: " + smallestEqual(nums1)); // Expected: 0

        int[] nums2 = {4, 3, 2, 1};
        System.out.println("Output 2: " + smallestEqual(nums2)); // Expected: 2

        int[] nums3 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0};
        System.out.println("Output 3: " + smallestEqual(nums3)); // Expected: -1
    }
}
