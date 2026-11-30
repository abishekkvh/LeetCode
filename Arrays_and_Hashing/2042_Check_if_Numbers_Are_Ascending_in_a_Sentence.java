/*
Problem: Check if Numbers Are Ascending in a Sentence (LeetCode 2042)
Category: Arrays & Hashing / String Parsing
Difficulty: Easy

Description:
A sentence is a list of tokens separated by a single space with no leading or trailing spaces.
Every token is either a positive number consisting of digits 0-9 with no leading zeros, or a word consisting of lowercase English letters.
Given a string s representing a sentence, you need to check if all the numbers in s are strictly increasing from left to right 
(i.e., other than the last number, each number is strictly smaller than the number on its right in s).
Return true if so, or false otherwise.

Approach:
Token Extraction and Monotonic Check:
1. Split sentence `s` by space delimiter into tokens.
2. Initialize `prev = 0` (all numbers in sentence are positive integers).
3. For each token:
   - Check if the token represents a number by examining its first character (`Character.isDigit(word.charAt(0))`).
   - If numeric, parse into an integer `num`.
   - If `num <= prev`, the strictly increasing invariant is violated -> return false.
   - Update `prev = num`.
4. If all numbers are strictly ascending, return true.

Time Complexity: O(n) where n is the length of string s
Space Complexity: O(n) to store split string tokens (or O(1) with in-place pointer scan)
*/

import java.util.*;

class CheckNumbersAscendingInSentence 
{
    public static boolean areNumbersAscending(String s) 
    {
        int prev = 0;
        String[] tokens = s.split(" ");

        for (String word : tokens) 
        {
            if (Character.isDigit(word.charAt(0))) 
            {
                int num = Integer.parseInt(word);

                if (num <= prev) 
                {
                    return false;
                }

                prev = num;
            }
        }

        return true;
    }

    public static void main(String[] args) 
    {
        String s1 = "1 box has 3 blue 4 red 6 green and 12 yellow marbles";
        System.out.println("Output 1: " + areNumbersAscending(s1)); // Expected: true

        String s2 = "hello world 5 x 5";
        System.out.println("Output 2: " + areNumbersAscending(s2)); // Expected: false

        String s3 = "sunset is at 7 51 pm overnight lows will be in the low 50 and 60 s";
        System.out.println("Output 3: " + areNumbersAscending(s3)); // Expected: false
    }
}
