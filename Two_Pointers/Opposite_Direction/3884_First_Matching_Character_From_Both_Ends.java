/*
Problem: First Matching Character From Both Ends (LeetCode 3884)
Category: Two Pointers / Opposite Direction
Difficulty: Easy

Description:
You are given a string s of length n consisting of lowercase English letters.
Return the smallest index i such that s[i] == s[n - i - 1].
If no such index exists, return -1.

Approach:
Opposite Direction Two Pointers:
1. Initialize two pointers `left = 0` and `right = n - 1` at opposite ends of string `s`.
2. While `left <= right`:
   - Compare `s.charAt(left)` and `s.charAt(right)`.
   - Since `left` starts at 0 and advances monotonically, the first match encountered is guaranteed to be the smallest matching index -> return `left`.
   - Advance both pointers inward (`left++`, `right--`).
3. If the pointers cross without finding any matching pair, return -1.

Time Complexity: O(n) where n is the length of string s (at most ceil(n / 2) comparisons)
Space Complexity: O(1) constant auxiliary space
*/

class FirstMatchingCharacterFromBothEnds 
{
    public static int firstMatchingIndex(String s) 
    {
        int left = 0;
        int right = s.length() - 1;

        while (left <= right) 
        {
            if (s.charAt(left) == s.charAt(right)) 
            {
                return left;
            }

            left++;
            right--;
        }

        return -1;
    }

    public static void main(String[] args) 
    {
        String s1 = "abcba";
        System.out.println("Output 1: " + firstMatchingIndex(s1)); // Expected: 0

        String s2 = "abcad";
        System.out.println("Output 2: " + firstMatchingIndex(s2)); // Expected: 2 (middle 'c' matches itself)

        String s3 = "abcd";
        System.out.println("Output 3: " + firstMatchingIndex(s3)); // Expected: -1
    }
}
