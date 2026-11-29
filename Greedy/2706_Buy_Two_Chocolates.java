/*
Problem: Buy Two Chocolates (LeetCode 2706)
Category: Greedy
Difficulty: Easy

Description:
You are given an integer array prices representing the prices of various chocolates in a store. You are also given a single integer money, which represents your initial amount of money.
You must buy exactly two chocolates such that you still have some non-negative leftover money. You would like to minimize the sum of the prices of the two chocolates you buy.
Return the amount of money you will have leftover after buying the two chocolates. If there is no way for you to buy two chocolates without ending up in debt, return money. Note that the leftover must be non-negative.

Approach:
Greedy Minimum Cost Selection:
1. To minimize the combined cost of buying two chocolates, greedily pick the two cheapest chocolates in the array.
2. Approach 1 (Sorting): Sort `prices` in ascending order. The two minimum prices are at index 0 and 1.
3. Approach 2 (Single Pass - Optimal): Traverse the array once, tracking the two smallest numbers (`min1` and `min2`).
4. Calculate `total = min1 + min2`. If `total <= money`, return `money - total`; otherwise, return `money`.

Time Complexity:
- Approach 1 (Sorting): O(n log n)
- Approach 2 (Single Pass): O(n)
Space Complexity: O(1) auxiliary space
*/

import java.util.*;

class BuyTwoChocolates 
{
    // Approach 1: Sorting - O(n log n)
    public static int buyChoco(int[] prices, int money) 
    {
        Arrays.sort(prices);
        int total = prices[0] + prices[1];

        return total <= money ? money - total : money;
    }

    // Approach 2: Single-pass linear scan - O(n)
    public static int buyChocoOptimal(int[] prices, int money) 
    {
        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;

        for (int p : prices) 
        {
            if (p < min1) 
            {
                min2 = min1;
                min1 = p;
            } 
            else if (p < min2) 
            {
                min2 = p;
            }
        }

        int total = min1 + min2;
        return total <= money ? money - total : money;
    }

    public static void main(String[] args) 
    {
        int[] prices1 = {1, 2, 2};
        int money1 = 3;
        System.out.println("Output 1 (Sorting): " + buyChoco(prices1, money1)); // Expected: 0
        System.out.println("Output 1 (Optimal): " + buyChocoOptimal(prices1, money1)); // Expected: 0

        int[] prices2 = {3, 2, 3};
        int money2 = 3;
        System.out.println("Output 2 (Sorting): " + buyChoco(prices2, money2)); // Expected: 3
        System.out.println("Output 2 (Optimal): " + buyChocoOptimal(prices2, money2)); // Expected: 3
    }
}
