/*
Problem: Water Bottles (LeetCode 1518)
Category: Math / Closed-Form Arithmetic
Difficulty: Easy

Description:
There are numBottles water bottles that are initially full of water. You can exchange numExchange empty water bottles from the market with one full water bottle.
The operation of drinking a full water bottle turns it into an empty bottle.
Given the two integers numBottles and numExchange, return the maximum number of water bottles you can drink.

Approach:
Closed-Form Mathematical Exchange Formula:
1. Initially, we can drink all `numBottles` full bottles.
2. Each exchange costs `numExchange` empty bottles and returns 1 full bottle (net loss of `numExchange - 1` empty bottles per exchange).
3. However, we must always retain at least 1 bottle at the end that cannot be exchanged (`numBottles - 1` exchangeable capacity).
4. Therefore, total bonus exchanges = `(numBottles - 1) / (numExchange - 1)`.
5. Total bottles drunk = `numBottles + (numBottles - 1) / (numExchange - 1)`.

Time Complexity: O(1) - direct arithmetic evaluation
Space Complexity: O(1) - constant auxiliary memory
*/

class WaterBottles 
{
    public static int numWaterBottles(int numBottles, int numExchange) 
    {
        return numBottles + ((numBottles - 1) / (numExchange - 1));
    }

    public static void main(String[] args) 
    {
        System.out.println("Output 1 (9, 3):  " + numWaterBottles(9, 3));   // Expected: 13
        System.out.println("Output 2 (15, 4): " + numWaterBottles(15, 4));  // Expected: 19
    }
}
