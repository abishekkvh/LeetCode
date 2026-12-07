/*
Problem: Minimum Number of Food Buckets to Feed the Hamsters (LeetCode 2086)
Category: Greedy
Difficulty: Medium

Description:
You are given a 0-indexed string hamsters where hamsters[i] is either:
- 'H' indicating that there is a hamster at index i, or
- '.' indicating that index i is empty.
You will add some number of food buckets at the empty indices in order to feed the hamsters.
A hamster can be fed if there is at least one food bucket to its left or to its right (index i - 1 or i + 1).
Return the minimum number of food buckets you need to place at empty indices to feed all the hamsters in the house, or -1 if it is impossible.

Approach:
Greedy Right-First Placement:
1. Convert `hamsters` to a mutable char array `arr` to mark placed food buckets with `'F'`.
2. Scan from left to right. When an unfed hamster `'H'` is encountered at index `i`:
   - If a bucket already exists to its left (`i > 0 && arr[i - 1] == 'F'`), the hamster is already fed -> skip (`continue`).
   - Greedy Choice: Prefer placing a bucket at `i + 1` (right side) if empty (`'.'`), because a bucket at `i + 1` can simultaneously feed a potential hamster at `i + 2`.
   - Fallback: Otherwise, place a bucket at `i - 1` (left side) if empty (`'.'`).
   - If neither side is empty, the hamster cannot be fed -> return `-1`.
3. Return total number of buckets placed (`count`).

Time Complexity: O(n) where n is the length of hamsters
Space Complexity: O(n) for the mutable character array (can be O(1) by skipping index i += 2 on right placement)
*/

class MinimumFoodBuckets 
{
    public static int minimumBuckets(String hamsters) 
    {
        char[] arr = hamsters.toCharArray();
        int count = 0;

        for (int i = 0; i < arr.length; i++) 
        {
            if (arr[i] == 'H') 
            {
                if (i > 0 && arr[i - 1] == 'F') 
                {
                    continue;
                } 
                else if (i + 1 < arr.length && arr[i + 1] == '.') 
                {
                    arr[i + 1] = 'F';
                    count++;
                } 
                else if (i > 0 && arr[i - 1] == '.') 
                {
                    arr[i - 1] = 'F';
                    count++;
                } 
                else 
                {
                    return -1;
                }
            }
        }

        return count;
    }

    public static void main(String[] args) 
    {
        String s1 = "H..H";
        System.out.println("Output 1: " + minimumBuckets(s1)); // Expected: 2

        String s2 = ".H.H.";
        System.out.println("Output 2: " + minimumBuckets(s2)); // Expected: 1

        String s3 = ".HHH.";
        System.out.println("Output 3: " + minimumBuckets(s3)); // Expected: -1
    }
}
