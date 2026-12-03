/*
Problem: Sort Items by Groups Respecting Dependencies (LeetCode 1203)
Category: Graph / Hierarchical Topological Sort
Difficulty: Hard

Description:
There are n items each belonging to zero or one of m groups where group[i] is the group that the i-th item belongs to and it's equal to -1 if the i-th item belongs to no group.
The items and the groups are zero indexed. A group can have no item belonging to it.
Return a sorted list of the items such that:
- The items that belong to the same group are next to each other in the sorted list.
- There are some relations between these items where beforeItems[i] is a list containing all the items that should come before the i-th item in the sorted array (to the left of the i-th item).
Return any solution if there is more than one solution and return an empty list if there is no solution.

Approach:
Dual-Level Topological Sort (Kahn's Algorithm):
1. Virtual Group Assignment: Assign a unique virtual group ID (`m++`) to every ungrouped item (`group[i] == -1`) so all items belong to a distinct group.
2. Graph Construction:
   - Build an `itemGraph` (with `itemDegree`) representing direct item-to-item dependencies (`prev -> i`).
   - Build a `groupGraph` (with `groupDegree`) representing cross-group dependencies (`group[prev] -> group[i]` whenever `group[prev] != group[i]`).
3. Two-Pass Topological Sort:
   - Run Kahn's BFS topological sort on `itemGraph` to establish a valid global item ordering (`itemOrder`). If a cycle exists (`itemOrder.size() != n`), return empty array.
   - Run Kahn's BFS topological sort on `groupGraph` to establish a valid group ordering (`groupOrder`). If a cycle exists (`groupOrder.size() != m`), return empty array.
4. Bucket & Emit:
   - Group items from `itemOrder` into buckets indexed by their group ID (preserving valid intra-group dependency order).
   - Iterate through groups in `groupOrder` and append each group's items to the final result array.

Time Complexity: O(V + E) where V = n + m (items + groups) and E = total dependency edges
Space Complexity: O(V + E) for adjacency lists, in-degree arrays, and topological sort queues
*/

import java.util.*;

class SortItemsByGroupsRespectingDependencies 
{
    public static int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) 
    {
        for (int i = 0; i < n; i++) 
        {
            if (group[i] == -1) 
            {
                group[i] = m++;
            }
        }

        List<List<Integer>> itemGraph = createGraph(n);
        List<List<Integer>> groupGraph = createGraph(m);

        int[] itemDegree = new int[n];
        int[] groupDegree = new int[m];

        for (int i = 0; i < n; i++) 
        {
            for (int prev : beforeItems.get(i)) 
            {
                itemGraph.get(prev).add(i);
                itemDegree[i]++;

                if (group[prev] != group[i]) 
                {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupDegree[group[i]]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemDegree);
        if (itemOrder.size() != n) 
        {
            return new int[0];
        }

        List<Integer> groupOrder = topoSort(groupGraph, groupDegree);
        if (groupOrder.size() != m) 
        {
            return new int[0];
        }

        List<List<Integer>> groupedItems = createGraph(m);
        for (int item : itemOrder) 
        {
            groupedItems.get(group[item]).add(item);
        }

        int[] ans = new int[n];
        int index = 0;

        for (int g : groupOrder) 
        {
            for (int item : groupedItems.get(g)) 
            {
                ans[index++] = item;
            }
        }

        return ans;
    }

    private static List<List<Integer>> createGraph(int n) 
    {
        List<List<Integer>> graph = new ArrayList<>(n);

        for (int i = 0; i < n; i++) 
        {
            graph.add(new ArrayList<>());
        }

        return graph;
    }

    private static List<Integer> topoSort(List<List<Integer>> graph, int[] degree) 
    {
        Queue<Integer> q = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>(degree.length);

        for (int i = 0; i < degree.length; i++) 
        {
            if (degree[i] == 0) 
            {
                q.offer(i);
            }
        }

        while (!q.isEmpty()) 
        {
            int node = q.poll();
            order.add(node);

            for (int next : graph.get(node)) 
            {
                if (--degree[next] == 0) 
                {
                    q.offer(next);
                }
            }
        }

        return order;
    }

    public static void main(String[] args) 
    {
        int n1 = 8;
        int m1 = 2;
        int[] group1 = {-1, -1, 1, 0, 0, 1, 0, -1};
        List<List<Integer>> beforeItems1 = Arrays.asList(
            Collections.emptyList(),
            Arrays.asList(6),
            Arrays.asList(5),
            Arrays.asList(6),
            Arrays.asList(3, 6),
            Collections.emptyList(),
            Collections.emptyList(),
            Collections.emptyList()
        );
        System.out.println("Output 1: " + Arrays.toString(sortItems(n1, m1, group1, beforeItems1)));

        int n2 = 8;
        int m2 = 2;
        int[] group2 = {-1, -1, 1, 0, 0, 1, 0, -1};
        List<List<Integer>> beforeItems2 = Arrays.asList(
            Collections.emptyList(),
            Arrays.asList(6),
            Arrays.asList(5),
            Arrays.asList(6),
            Arrays.asList(3),
            Collections.emptyList(),
            Arrays.asList(4),
            Collections.emptyList()
        );
        System.out.println("Output 2: " + Arrays.toString(sortItems(n2, m2, group2, beforeItems2))); // Expected: []
    }
}
