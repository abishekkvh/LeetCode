/*
Problem: Resulting String After Adjacent Removals (LeetCode 3561)
Category: Stack & Queue / LIFO Evaluation
Difficulty: Medium

Description:
You are given a string s consisting of lowercase English letters.
Repeatedly remove the leftmost pair of adjacent characters that are consecutive in the alphabet
(either order, including circular wrap-around between 'a' and 'z').
Return the resulting string after all possible adjacent removals have been performed.

Approach:
LIFO Stack Simulation via StringBuilder:
1. Maintain a `StringBuilder` acting as a character stack.
2. Iterate through each character `ch` in string `s`:
   - If the stack is non-empty, compute the absolute ASCII difference `diff = Math.abs(ch - sb.charAt(sb.length() - 1))`.
   - Two characters are circularly consecutive if `diff == 1` (e.g., 'a' & 'b') or `diff == 25` ('a' & 'z').
   - If consecutive, pop the top character (`sb.deleteCharAt(sb.length() - 1)`) and discard `ch`.
   - Otherwise, push `ch` onto the stack (`sb.append(ch)`).
3. Return the remaining characters as a string.

Time Complexity: O(n) where n is the length of string s (each character is pushed and popped at most once)
Space Complexity: O(n) for the StringBuilder stack
*/

class ResultingStringAfterAdjacentRemovals 
{
    public static String resultingString(String s) 
    {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) 
        {
            char ch = s.charAt(i);

            if (sb.length() >= 1) 
            {
                int diff = Math.abs(ch - sb.charAt(sb.length() - 1));

                if (diff == 1 || diff == 25) 
                {
                    sb.deleteCharAt(sb.length() - 1);
                    continue;
                }
            }

            sb.append(ch);
        }

        return sb.toString();
    }

    public static void main(String[] args) 
    {
        String s1 = "abc";
        System.out.println("Output 1: \"" + resultingString(s1) + "\""); // Expected: "c"

        String s2 = "adcb";
        System.out.println("Output 2: \"" + resultingString(s2) + "\""); // Expected: ""

        String s3 = "zadb";
        System.out.println("Output 3: \"" + resultingString(s3) + "\""); // Expected: "db"
    }
}
