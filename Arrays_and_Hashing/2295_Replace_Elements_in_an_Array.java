/*
Problem: Replace Elements in an Array (LeetCode 2295)
Category: Arrays & Hashing / Inverted Index Map
Difficulty: Medium

Description:
You are given a 0-indexed array nums that consists of n distinct positive integers. Apply m operations to this array, where in the ith operation you replace the number operations[i][0] with operations[i][1].
It is guaranteed that in the ith operation:
- operations[i][0] exists in nums.
- operations[i][1] does not exist in nums.
Return the array obtained after applying all the operations.

Approach:
Value-to-Index Inverted Hash Map:
1. Build a `HashMap<Integer, Integer>` mapping each element value in `nums` to its current array index.
2. For each `[oldVal, newVal]` pair in `operations`:
   - Look up `index = map.get(oldVal)` in O(1) time.
   - Update `nums[index] = newVal` in-place.
   - Remove `oldVal` from the map and insert `(newVal, index)` to maintain the value-to-index invariant.
3. Return the mutated `nums` array.

Time Complexity: O(n + m) where n = nums.length and m = operations.length
Space Complexity: O(n) for storing the value-to-index HashMap
*/

import java.util.*;

class ReplaceElementsInArray 
{
    public static int[] arrayChange(int[] nums, int[][] operations) 
    {
        Map<Integer, Integer> indexMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) 
        {
            indexMap.put(nums[i], i);
        }

        for (int[] operation : operations) 
        {
            int oldVal = operation[0];
            int newVal = operation[1];

            int index = indexMap.get(oldVal);
            nums[index] = newVal;

            indexMap.remove(oldVal);
            indexMap.put(newVal, index);
        }

        return nums;
    }

    public static void main(String[] args) 
    {
        int[] nums1 = {1, 2, 4, 6};
        int[][] ops1 = {{1, 3}, {4, 7}, {6, 1}};
        System.out.println("Output 1: " + Arrays.toString(arrayChange(nums1, ops1))); // Expected: [3, 2, 7, 1]

        int[] nums2 = {1, 2};
        int[][] ops2 = {{1, 3}, {2, 1}, {3, 2}};
        System.out.println("Output 2: " + Arrays.toString(arrayChange(nums2, ops2))); // Expected: [2, 1]
    }
}
