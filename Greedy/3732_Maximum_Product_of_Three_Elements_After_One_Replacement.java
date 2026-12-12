/*
Problem: Maximum Product of Three Elements After One Replacement (LeetCode 3732)
Category: Greedy
Difficulty: Medium

Description:
You are given an integer array nums. You must replace exactly one element in the array with any integer value in the range [-10^5, 10^5] (inclusive).
After making this single replacement, return the maximum possible product of any three elements chosen from distinct indices in the modified array.

Approach:
Greedy Magnitude Maximization + Sign Alignment:
1. To maximize the product magnitude of 3 elements where one element can be replaced by ±10^5,
   the optimal replacement always takes maximum magnitude 100,000, with its sign chosen to make the overall product non-negative.
2. The remaining two multipliers must be the two elements in `nums` with the largest absolute values (`maxAbs1` and `maxAbs2`).
3. Scan `nums` once, tracking `maxAbs1 >= maxAbs2` using `Math.abs((long) num)` (comparing strictly on absolute values avoids negative-comparison bugs, and initializing to 0 safely handles zeros).
4. Return `maxAbs1 * maxAbs2 * 100_000L`.

Time Complexity: O(n) where n is the length of nums (single pass)
Space Complexity: O(1) constant auxiliary memory
*/

class MaximumProductAfterOneReplacement 
{
    public static long maxProduct(int[] nums) 
    {
        long maxAbs1 = 0;
        long maxAbs2 = 0;

        for (int num : nums) 
        {
            long absVal = Math.abs((long) num);

            if (absVal > maxAbs1) 
            {
                maxAbs2 = maxAbs1;
                maxAbs1 = absVal;
            } 
            else if (absVal > maxAbs2) 
            {
                maxAbs2 = absVal;
            }
        }

        return maxAbs1 * maxAbs2 * 100_000L;
    }

    public static void main(String[] args) 
    {
        int[] nums1 = {-5, 7, 0};
        System.out.println("Output 1: " + maxProduct(nums1)); // Expected: 3500000

        int[] nums2 = {-10, 5, 2};
        System.out.println("Output 2: " + maxProduct(nums2)); // Expected: 5000000

        int[] nums3 = {5, 0, 0};
        System.out.println("Output 3: " + maxProduct(nums3)); // Expected: 0
    }
}
