/*
Problem: Find the Mirror Exception (LeetCode 4125)
Category: Arrays & Hashing / Hash Set Lookup
Difficulty: Easy

Description:
You are given an integer array nums. An element is a mirror exception if reversing its decimal digits
(ignoring leading zeros) produces an integer that is not present in nums.
Return a mirror exception from nums, or -1 if no such element exists.

Approach:
Hash Set + Digit Reversal:
1. Insert all elements from `nums` into a `HashSet<Integer>` for O(1) average-time membership queries.
2. Iterate through `nums`:
   - Compute `rev(num)` by extracting digits from right to left (`reverse = reverse * 10 + num % 10`).
   - If `!set.contains(rev(num))`, return `num` as the mirror exception.
3. If every element's digit-reversal exists in `nums`, return `-1`.

Time Complexity: O(n * d) where n = nums.length and d is the number of digits per integer (at most 10 -> O(n))
Space Complexity: O(n) for the HashSet
*/

import java.util.*;

class FindMirrorException 
{
    public static int findMirrorException(int[] nums) 
    {
        Set<Integer> seen = new HashSet<>();

        for (int num : nums) 
        {
            seen.add(num);
        }

        for (int num : nums) 
        {
            if (!seen.contains(rev(num))) 
            {
                return num;
            }
        }

        return -1;
    }

    private static int rev(int num) 
    {
        int reverse = 0;

        while (num > 0) 
        {
            int digit = num % 10;
            reverse = (reverse * 10) + digit;
            num /= 10;
        }

        return reverse;
    }

    public static void main(String[] args) 
    {
        int[] nums1 = {1, 2, 3, 4, 5};
        System.out.println("Output 1: " + findMirrorException(nums1)); // Expected: -1

        int[] nums2 = {12, 21, 34, 55};
        System.out.println("Output 2: " + findMirrorException(nums2)); // Expected: 34 (rev(34) = 43 missing)
    }
}
