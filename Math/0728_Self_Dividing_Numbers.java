/*
Problem: Self Dividing Numbers (LeetCode 728)
Category: Math / Number Theory
Difficulty: Easy

Description:
A self-dividing number is a number that is divisible by every digit it contains.
For example, 128 is a self-dividing number because 128 % 1 == 0, 128 % 2 == 0, and 128 % 8 == 0.
A self-dividing number is not allowed to contain the digit zero.
Given two integers left and right, return a list of all the self-dividing numbers in the range [left, right] (both inclusive).

Approach:
Digit Extraction & Divisibility Check:
1. Iterate through each integer `i` in `[left, right]`.
2. For each candidate `number`, extract digits right-to-left using `% 10` and `/ 10`:
   - If `digit == 0` or `originalNumber % digit != 0`, the number is not self-dividing -> return false.
3. If all digits divide the original number cleanly, append it to the result list.

Time Complexity: O(D * log10(right)) where D = right - left + 1
Space Complexity: O(1) auxiliary space (excluding the output list)
*/

import java.util.*;

class SelfDividingNumbers 
{
    public static List<Integer> selfDividingNumbers(int left, int right) 
    {
        List<Integer> list = new ArrayList<>();

        for (int i = left; i <= right; i++) 
        {
            if (isSelfDividing(i)) 
            {
                list.add(i);
            }
        }

        return list;
    }

    private static boolean isSelfDividing(int number) 
    {
        int temp = number;

        while (temp != 0) 
        {
            int digit = temp % 10;

            if (digit == 0 || number % digit != 0) 
            {
                return false;
            }

            temp /= 10;
        }

        return true;
    }

    public static void main(String[] args) 
    {
        int left1 = 1, right1 = 22;
        System.out.println("Output 1: " + selfDividingNumbers(left1, right1));
        // Expected: [1, 2, 3, 4, 5, 6, 7, 8, 9, 11, 12, 15, 22]

        int left2 = 47, right2 = 85;
        System.out.println("Output 2: " + selfDividingNumbers(left2, right2));
        // Expected: [48, 55, 66, 77]
    }
}
