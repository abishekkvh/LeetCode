/*
Problem: Smallest String With Swaps (LeetCode 1202)
Category: Graph / Disjoint Set Union (Union-Find)
Difficulty: Medium

Description:
You are given a string s, and an array of pairs of indices in the string pairs where pairs[i] = [a, b] indicates 2 indices(0-indexed) of the string.
You can swap the characters at any pair of indices in the given pairs any number of times.
Return the lexicographically smallest string that s can be changed to after using the swaps.

Approach:
Disjoint Set Union (Union-Find) + Component Sorting:
1. Treat each index of string `s` as a node in a graph, and each swap pair `[a, b]` as an undirected edge.
2. Any two indices in the same connected component can be freely rearranged into any permutation via repeated swaps.
3. Use Union-Find with path compression to group connected indices into disjoint sets.
4. Collect the characters belonging to each connected component (keyed by component root) and sort each component's characters lexicographically.
5. Reconstruct the resulting string by iterating `i` from `0` to `n - 1`, looking up `find(parent, i)`, and appending the next smallest available character from that component.

Time Complexity: O((V + E) * α(V) + V log V) where V = s.length() and E = pairs.size()
Space Complexity: O(V) for the parent array, component character map, and position tracker
*/

import java.util.*;

class SmallestStringWithSwaps 
{
    public static String smallestStringWithSwaps(String s, List<List<Integer>> pairs) 
    {
        int n = s.length();
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) 
        {
            parent[i] = i;
        }

        for (List<Integer> pair : pairs) 
        {
            union(parent, pair.get(0), pair.get(1));
        }

        Map<Integer, List<Character>> componentMap = new HashMap<>();
        for (int i = 0; i < n; i++) 
        {
            int root = find(parent, i);
            componentMap.computeIfAbsent(root, k -> new ArrayList<>()).add(s.charAt(i));
        }

        for (List<Character> chars : componentMap.values()) 
        {
            Collections.sort(chars);
        }

        int[] pos = new int[n];
        StringBuilder ans = new StringBuilder(n);

        for (int i = 0; i < n; i++) 
        {
            int root = find(parent, i);
            ans.append(componentMap.get(root).get(pos[root]++));
        }

        return ans.toString();
    }

    private static int find(int[] parent, int index) 
    {
        if (parent[index] == index) 
        {
            return index;
        }

        return parent[index] = find(parent, parent[index]);
    }

    private static void union(int[] parent, int a, int b) 
    {
        int rootA = find(parent, a);
        int rootB = find(parent, b);

        if (rootA != rootB) 
        {
            parent[rootB] = rootA;
        }
    }

    public static void main(String[] args) 
    {
        String s1 = "dcab";
        List<List<Integer>> pairs1 = Arrays.asList(
            Arrays.asList(0, 3),
            Arrays.asList(1, 2)
        );
        System.out.println("Output 1: " + smallestStringWithSwaps(s1, pairs1)); // Expected: "bacd"

        String s2 = "dcab";
        List<List<Integer>> pairs2 = Arrays.asList(
            Arrays.asList(0, 3),
            Arrays.asList(1, 2),
            Arrays.asList(0, 2)
        );
        System.out.println("Output 2: " + smallestStringWithSwaps(s2, pairs2)); // Expected: "abcd"
    }
}
