/*
Problem: Valid Arrangement of Pairs (LeetCode 2097)
Category: Graph / Eulerian Path (Hierholzer's Algorithm)
Difficulty: Hard

Description:
You are given a 0-indexed 2D integer array pairs where pairs[i] = [start_i, end_i].
An arrangement of pairs is valid if for every index i where 1 <= i < pairs.length, we have end_{i-1} == start_i.
Return any valid arrangement of pairs. Note that the inputs will be generated such that there exists a valid arrangement of pairs.

Approach:
Hierholzer's Algorithm for Directed Eulerian Path:
1. Graph & Degree Construction:
   - Model each pair `[u, v]` as a directed edge `u -> v` in an adjacency list.
   - Track `outDegree[u]` and `inDegree[v]` for all vertices.
2. Start Vertex Selection:
   - For a valid Eulerian path, either every vertex has `outDegree == inDegree` (Eulerian circuit; any vertex with outgoing edges can start),
     or exactly one vertex has `outDegree - inDegree == 1` (must be `startNode`).
3. Iterative Hierholzer's Traversal:
   - Push `startNode` onto an explicit stack.
   - While stack is non-empty, inspect top `node`:
     - If `node` still has unused outgoing edges, remove one neighbor (`remove(size - 1)` for O(1) pop) and push it onto the stack.
     - Otherwise, `node` is stuck (all outgoing edges explored) -> pop and append to `path`.
4. Path Reconstruction:
   - Reverse `path` to obtain the vertices in forward traversal order.
   - Convert consecutive vertices `[path[i], path[i + 1]]` into the `pairs.length x 2` result array.

Time Complexity: O(V + E) where E = pairs.length and V = distinct endpoints
Space Complexity: O(V + E) for the adjacency list, degree maps, explicit stack, and path list
*/

import java.util.*;

class ValidArrangementOfPairs 
{
    public static int[][] validArrangement(int[][] pairs) 
    {
        Map<Integer, Integer> inDegree = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();
        Map<Integer, List<Integer>> adjacencyList = new HashMap<>();

        for (int[] pair : pairs) 
        {
            adjacencyList.computeIfAbsent(pair[0], k -> new ArrayList<>()).add(pair[1]);
            outDegree.put(pair[0], outDegree.getOrDefault(pair[0], 0) + 1);
            inDegree.put(pair[1], inDegree.getOrDefault(pair[1], 0) + 1);
        }

        int startNode = pairs[0][0];
        for (int node : adjacencyList.keySet()) 
        {
            if (outDegree.getOrDefault(node, 0) - inDegree.getOrDefault(node, 0) == 1) 
            {
                startNode = node;
                break;
            }
        }

        Stack<Integer> st = new Stack<>();
        List<Integer> path = new ArrayList<>();
        st.push(startNode);

        while (!st.isEmpty()) 
        {
            int node = st.peek();
            List<Integer> neighbors = adjacencyList.get(node);

            if (neighbors != null && !neighbors.isEmpty()) 
            {
                int next = neighbors.remove(neighbors.size() - 1);
                st.push(next);
            } 
            else 
            {
                path.add(st.pop());
            }
        }

        Collections.reverse(path);

        int[][] valid = new int[pairs.length][2];
        for (int i = 0; i < path.size() - 1; i++) 
        {
            valid[i][0] = path.get(i);
            valid[i][1] = path.get(i + 1);
        }

        return valid;
    }

    public static void main(String[] args) 
    {
        int[][] pairs1 = {{5, 1}, {4, 5}, {11, 9}, {9, 4}};
        System.out.println("Output 1: " + Arrays.deepToString(validArrangement(pairs1)));
        // Expected: [[11, 9], [9, 4], [4, 5], [5, 1]]

        int[][] pairs2 = {{1, 3}, {3, 2}, {2, 1}};
        System.out.println("Output 2: " + Arrays.deepToString(validArrangement(pairs2)));
        // Valid cycle arrangement e.g. [[1, 3], [3, 2], [2, 1]]

        int[][] pairs3 = {{1, 2}, {1, 3}, {2, 1}};
        System.out.println("Output 3: " + Arrays.deepToString(validArrangement(pairs3)));
        // Expected: [[1, 2], [2, 1], [1, 3]]
    }
}
