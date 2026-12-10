/*
Problem: Match Substring After Replacement (LeetCode 2301)
Category: Arrays & Hashing / Direct-Address Lookup Table
Difficulty: Hard

Description:
You are given two strings s and sub. You are also given a 2D character array mappings where mappings[i] = [old_i, new_i] indicates that you may perform the following operation any number of times:
- Replace a character old_i of sub with new_i.
Each character in sub cannot be replaced more than once.
Return true if it is possible to make sub a substring of s by replacing zero or more characters according to mappings. Otherwise, return false.

Approach:
2D Direct-Address Lookup Table + Substring Verification:
1. Build a fixed 128 x 128 boolean table `canMap[oldChar][newChar]` for O(1) ASCII character replacement queries.
2. Slide a window of length `sub.length()` across every starting position `i` in `[0, s.length() - sub.length()]`:
   - Compare each character `current = sub.charAt(j)` against `target = s.charAt(i + j)`.
   - A position matches if `current == target` (no replacement needed) OR `canMap[current][target]` is true.
   - If any position fails to match, break early and advance the starting index `i`.
3. If an entire window matches, return `true`; if no alignment succeeds, return `false`.

Time Complexity: O(M + N * K) where M = mappings.length, N = s.length(), K = sub.length()
Space Complexity: O(1) - fixed 128 x 128 ASCII lookup matrix
*/

class MatchSubstringAfterReplacement 
{
    public static boolean matchReplacement(String s, String sub, char[][] mappings) 
    {
        boolean[][] canMap = new boolean[128][128];

        for (char[] pair : mappings) 
        {
            canMap[pair[0]][pair[1]] = true;
        }

        for (int i = 0; i <= s.length() - sub.length(); i++) 
        {
            boolean isMatch = true;

            for (int j = 0; j < sub.length(); j++) 
            {
                char target = s.charAt(i + j);
                char current = sub.charAt(j);

                if (current != target && !canMap[current][target]) 
                {
                    isMatch = false;
                    break;
                }
            }

            if (isMatch) 
            {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) 
    {
        String s1 = "fool3e7bar";
        String sub1 = "leet";
        char[][] map1 = {{'e', '3'}, {'t', '7'}, {'t', '8'}};
        System.out.println("Output 1: " + matchReplacement(s1, sub1, map1)); // Expected: true

        String s2 = "fooleetbar";
        String sub2 = "f00l";
        char[][] map2 = {{'o', '0'}};
        System.out.println("Output 2: " + matchReplacement(s2, sub2, map2)); // Expected: false

        String s3 = "Fool33tbaR";
        String sub3 = "leetd";
        char[][] map3 = {{'e', '3'}, {'t', '7'}, {'t', '8'}, {'d', 'b'}, {'p', 'b'}};
        System.out.println("Output 3: " + matchReplacement(s3, sub3, map3)); // Expected: true
    }
}
