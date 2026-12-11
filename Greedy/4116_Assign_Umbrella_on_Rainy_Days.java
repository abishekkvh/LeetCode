/*
Problem: Assign Umbrella on Rainy Days (LeetCode 4116)
Category: Greedy / Simulation
Difficulty: Easy

Description:
You are given a binary array rain where rain[i] == 1 indicates it rains on day i and rain[i] == 0 otherwise.
Alice and Bob share an umbrella according to the daily weather rules and usage balancing criteria.
Return an array of strings ("Alice", "Bob", or "None") representing the assignment for each day.

Approach:
Greedy Day-by-Day Umbrella Assignment:
1. Maintain running usage counters `aliceCount` and `bobCount`.
2. Iterate through each day `i`:
   - If `rain[i] == 0`, assign `"None"`.
   - If `rain[i] == 1`:
     - On the last day (`i == rain.length - 1`) or if the following day is dry (`rain[i + 1] == 0`), assign to `"Bob"` and increment `bobCount`.
     - If consecutive rainy days occur (`rain[i + 1] == 1`), assign to `"Alice"` when `aliceCount <= bobCount`, otherwise `"Bob"`, updating the respective counter.
3. Return the assignment array.

Time Complexity: O(n) where n is the length of rain
Space Complexity: O(1) auxiliary space (excluding the output array of size n)
*/

import java.util.*;

class AssignUmbrellaOnRainyDays 
{
    public static String[] assignUmbrella(int[] rain) 
    {
        String[] result = new String[rain.length];
        int aliceCount = 0;
        int bobCount = 0;

        for (int i = 0; i < rain.length; i++) 
        {
            if (rain[i] == 1) 
            {
                if (i == rain.length - 1) 
                {
                    result[i] = "Bob";
                    bobCount++;
                    break;
                }

                if (rain[i + 1] == 1) 
                {
                    if (aliceCount <= bobCount) 
                    {
                        result[i] = "Alice";
                        aliceCount++;
                    } 
                    else 
                    {
                        result[i] = "Bob";
                        bobCount++;
                    }
                } 
                else 
                {
                    result[i] = "Bob";
                    bobCount++;
                }
            } 
            else 
            {
                result[i] = "None";
            }
        }

        return result;
    }

    public static void main(String[] args) 
    {
        int[] rain1 = {1, 1, 1, 1, 1};
        System.out.println("Output 1: " + Arrays.toString(assignUmbrella(rain1)));
        // Expected: [Alice, Bob, Alice, Bob, Bob]

        int[] rain2 = {1, 0, 1, 1, 0};
        System.out.println("Output 2: " + Arrays.toString(assignUmbrella(rain2)));
        // Expected: [Bob, None, Alice, Bob, None]
    }
}
