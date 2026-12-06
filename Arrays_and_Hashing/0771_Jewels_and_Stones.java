/*
Problem: Jewels and Stones (LeetCode 771)
Category: Arrays & Hashing / Hash Set & Frequency Table
Difficulty: Easy

Description:
You're given strings jewels representing the types of stones that are jewels, and stones representing the stones you have.
Each character in stones is a type of stone you have. You want to know how many of the stones you have are also jewels.
Letters are case sensitive, so "a" is considered a different type of stone from "A".

Approach:
Hash Set / Hash Map Membership Lookup:
1. Store every distinct jewel character from `jewels` into a `HashSet<Character>` (or `HashMap` frequency counter).
2. Iterate through each stone character in `stones`:
   - Check in O(1) average time whether the character exists in the jewel set.
   - Increment `count` whenever a match is found.
3. Return the total count.

Time Complexity: O(J + S) where J = jewels.length() and S = stones.length()
Space Complexity: O(J) — bounded by at most 52 distinct English letters (O(1) constant upper bound)
*/

import java.util.*;

class JewelsAndStones 
{
    public static int numJewelsInStones(String jewels, String stones) 
    {
        Set<Character> jewelSet = new HashSet<>();

        for (int i = 0; i < jewels.length(); i++) 
        {
            jewelSet.add(jewels.charAt(i));
        }

        int count = 0;
        for (int i = 0; i < stones.length(); i++) 
        {
            if (jewelSet.contains(stones.charAt(i))) 
            {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) 
    {
        String jewels1 = "aA";
        String stones1 = "aAAbbbb";
        System.out.println("Output 1: " + numJewelsInStones(jewels1, stones1)); // Expected: 3

        String jewels2 = "z";
        String stones2 = "ZZ";
        System.out.println("Output 2: " + numJewelsInStones(jewels2, stones2)); // Expected: 0
    }
}
