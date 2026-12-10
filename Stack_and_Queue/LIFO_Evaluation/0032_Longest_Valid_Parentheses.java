/*
Problem: Longest Valid Parentheses (LeetCode 32)
Category: Stack & Queue / LIFO Evaluation
Difficulty: Hard

Description:
Given a string containing just the characters '(' and ')', return the length of the longest valid (well-formed) parentheses substring.

Approach 1 (Optimal Bidirectional Two-Pass Scan - O(1) Space):
1. Left-to-Right Pass: Count `left` ('(') and `right` (')').
   - Whenever `left == right`, update `maxLen = max(maxLen, 2 * left)`.
   - Whenever `right > left`, the prefix is invalid -> reset both counters to 0.
2. Right-to-Left Pass: Handle cases with excess unmatched `'('` (e.g., `"(()"`).
   - Count `left` and `right`. Whenever `left == right`, update `maxLen = max(maxLen, 2 * left)`.
   - Whenever `left > right`, the suffix is invalid -> reset both counters to 0.

Approach 2 (LIFO Stack of Unmatched Indices - O(n) Space):
1. Push `-1` onto the stack as a base boundary index.
2. Traverse `s`:
   - If `'('`, push index `i`.
   - If `')'`, pop top index. If stack becomes empty, push `i` as the new unmatched boundary; else update `maxLen = max(maxLen, i - stack.peek())`.

Time Complexity: O(n) for both approaches where n is the length of string s
Space Complexity:
- Approach 1: O(1) constant auxiliary space
- Approach 2: O(n) for the index stack
*/

import java.util.*;

class LongestValidParentheses 
{
    // Approach 1: Bidirectional two-pass counter scan (O(1) space)
    public static int longestValidParentheses(String s) 
    {
        int left = 0;
        int right = 0;
        int maxLen = 0;

        for (int i = 0; i < s.length(); i++) 
        {
            if (s.charAt(i) == '(') 
            {
                left++;
            } 
            else 
            {
                right++;
            }

            if (left == right) 
            {
                maxLen = Math.max(maxLen, 2 * left);
            } 
            else if (right > left) 
            {
                left = 0;
                right = 0;
            }
        }

        left = 0;
        right = 0;

        for (int i = s.length() - 1; i >= 0; i--) 
        {
            if (s.charAt(i) == '(') 
            {
                left++;
            } 
            else 
            {
                right++;
            }

            if (left == right) 
            {
                maxLen = Math.max(maxLen, 2 * left);
            } 
            else if (left > right) 
            {
                left = 0;
                right = 0;
            }
        }

        return maxLen;
    }

    // Approach 2: LIFO Stack storing unmatched boundary indices (O(n) space)
    public static int longestValidParenthesesStack(String s) 
    {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        int maxLen = 0;

        for (int i = 0; i < s.length(); i++) 
        {
            if (s.charAt(i) == '(') 
            {
                stack.push(i);
            } 
            else 
            {
                stack.pop();
                if (stack.isEmpty()) 
                {
                    stack.push(i);
                } 
                else 
                {
                    maxLen = Math.max(maxLen, i - stack.peek());
                }
            }
        }

        return maxLen;
    }

    public static void main(String[] args) 
    {
        String s1 = "(()";
        System.out.println("Output 1 (Scan):  " + longestValidParentheses(s1));      // Expected: 2
        System.out.println("Output 1 (Stack): " + longestValidParenthesesStack(s1)); // Expected: 2

        String s2 = ")()())";
        System.out.println("Output 2 (Scan):  " + longestValidParentheses(s2));      // Expected: 4
        System.out.println("Output 2 (Stack): " + longestValidParenthesesStack(s2)); // Expected: 4

        String s3 = "()(()";
        System.out.println("Output 3 (Scan):  " + longestValidParentheses(s3));      // Expected: 2
        System.out.println("Output 3 (Stack): " + longestValidParenthesesStack(s3)); // Expected: 2
    }
}
