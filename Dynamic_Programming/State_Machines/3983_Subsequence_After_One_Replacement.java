/*
Problem: Subsequence After One Replacement (LeetCode 3983)
Category: Dynamic Programming / State Machines
Difficulty: Medium

Description:
You are given two strings s and t. You are allowed to replace at most one character in s with any lowercase English letter.
Return true if it is possible to make s a subsequence of t after at most one replacement, or false otherwise.

Approach:
Rolling Two-State DP State Machine:
Track the maximum prefix length of `s` matchable while scanning `t` character by character:
1. `p0`: longest prefix length of `s` matched using **0 replacements**.
2. `p1`: longest prefix length of `s` matched using **at most 1 replacement**.
3. For each character `ch` in `t`:
   - `nextP1` can retain `p1` (skip `ch`).
   - If `p1 < n && s.charAt(p1) == ch`, extend the 1-replacement prefix: `nextP1 = p1 + 1`.
   - If `p0 < n`, spend the single allowed replacement on `ch` to transition from `p0` to `p0 + 1`: `nextP1 = Math.max(nextP1, p0 + 1)`.
   - If `p0 < n && s.charAt(p0) == ch`, advance the 0-replacement state: `p0 = p0 + 1`.
   - Commit `p1 = nextP1`. If `p1 == n`, all characters of `s` are matched -> return `true`.
4. After scanning `t`, return `p1 == n`.

Time Complexity: O(|t|) single pass over string t
Space Complexity: O(1) constant auxiliary state variables
*/

class SubsequenceAfterOneReplacement 
{
    public static boolean canMakeSubsequence(String s, String t) 
    {
        int n = s.length();
        int m = t.length();

        if (n > m) 
        {
            return false;
        }

        if (n == 0) 
        {
            return true;
        }

        int p0 = 0;
        int p1 = 0;

        for (int i = 0; i < m; i++) 
        {
            char ch = t.charAt(i);
            int nextP1 = p1;

            if (p1 < n && s.charAt(p1) == ch) 
            {
                nextP1 = p1 + 1;
            }

            if (p0 < n) 
            {
                nextP1 = Math.max(nextP1, p0 + 1);
            }

            if (p0 < n && s.charAt(p0) == ch) 
            {
                p0++;
            }

            p1 = nextP1;

            if (p1 == n) 
            {
                return true;
            }
        }

        return p1 == n;
    }

    public static void main(String[] args) 
    {
        System.out.println("Output 1: " + canMakeSubsequence("abc", "ahbgdc")); // Expected: true (0 replacements)
        System.out.println("Output 2: " + canMakeSubsequence("axc", "ahbgdc")); // Expected: true (replace 'x' -> 'b')
        System.out.println("Output 3: " + canMakeSubsequence("xyz", "ahbgdc")); // Expected: false
    }
}
