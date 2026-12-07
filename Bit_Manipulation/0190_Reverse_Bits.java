/*
Problem: Reverse Bits (LeetCode 190)
Category: Bit Manipulation
Difficulty: Easy

Description:
Reverse bits of a given 32 bits unsigned integer.

Approach:
Bit-by-Bit Shift and Accumulate:
1. Initialize `result = 0`.
2. Loop exactly 32 times (once for each bit in a 32-bit integer):
   - Shift `result` left by 1 bit (`result << 1`) to make space for the next bit.
   - Extract the least significant bit of `n` (`n & 1`) and combine via bitwise OR.
   - Unsigned right-shift `n` by 1 (`n >>>= 1`) to process the next bit cleanly regardless of sign bit.
3. Return `result`.

Time Complexity: O(1) - fixed 32 bit iterations
Space Complexity: O(1) - constant auxiliary memory
*/

class ReverseBits 
{
    public static int reverseBits(int n) 
    {
        int result = 0;

        for (int i = 0; i < 32; i++) 
        {
            result = (result << 1) | (n & 1);
            n >>>= 1;
        }

        return result;
    }

    public static void main(String[] args) 
    {
        int n1 = 43261596;
        System.out.println("Output 1: " + reverseBits(n1)); // Expected: 964176192

        int n2 = -3;
        System.out.println("Output 2: " + reverseBits(n2)); // Expected: -1073741825
    }
}
