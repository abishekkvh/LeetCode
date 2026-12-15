/*
Problem: Find the Peaks (LeetCode 2951)
Category: Arrays & Hashing / Linear Scan
Difficulty: Easy

Description:
You are given a 0-indexed array mountain. Your task is to find all the peaks in the mountain array.
Return an array that consists of indices of peaks in the given array in any order.
Notes:
- A peak is defined as an element that is strictly greater than its neighboring elements.
- The first and last elements of the array are not a peak.

Approach:
Single-Pass Interior Element Scan:
1. Since boundary elements (index 0 and index n - 1) cannot be peaks, iterate `i` from `1` to `mountain.length - 2`.
2. Check whether `mountain[i] > mountain[i - 1] && mountain[i] > mountain[i + 1]`.
3. If both conditions hold, append index `i` to the result list.
4. Return the collected indices.

Time Complexity: O(n) where n is the length of mountain
Space Complexity: O(1) auxiliary space (excluding the output list)
*/

import java.util.*;

class FindThePeaks 
{
    public static List<Integer> findPeaks(int[] mountain) 
    {
        List<Integer> peaks = new ArrayList<>();

        for (int i = 1; i < mountain.length - 1; i++) 
        {
            if (mountain[i] > mountain[i - 1] && mountain[i] > mountain[i + 1]) 
            {
                peaks.add(i);
            }
        }

        return peaks;
    }

    public static void main(String[] args) 
    {
        int[] mountain1 = {2, 4, 4};
        System.out.println("Output 1: " + findPeaks(mountain1)); // Expected: []

        int[] mountain2 = {1, 4, 3, 8, 5};
        System.out.println("Output 2: " + findPeaks(mountain2)); // Expected: [1, 3]
    }
}
