/*
Problem: Find All Groups of Farmland (LeetCode 1992)
Category: Graph / Grid Traversal & Connected Components
Difficulty: Medium

Description:
You are given a 0-indexed m x n binary matrix land where a 0 represents a hectare of forested land and a 1 represents a hectare of farmland.
To keep the land organized, there are designated rectangular areas of hectares that consist entirely of farmland.
These rectangular areas are called groups. No two groups are adjacent, meaning farmland in one group is not four-directionally adjacent to another farmland in a different group.
Return a 2D array containing the 4-length arrays [r1, c1, r2, c2] describing the top left and bottom right corners of each group of farmland.

Approach:
Connected Rectangular Component Boundary Expansion:
1. Scan the matrix from top-left to bottom-right.
2. Whenever an unvisited farmland cell `(i, j)` (`land[i][j] == 1`) is encountered, it must be the top-left corner of a rectangular farmland group.
3. Expand downward along column `j` to find `bottomRow`, and rightward along row `i` to find `rightCol`.
4. Record `[i, j, bottomRow, rightCol]` in the result list.
5. Mark every cell within the rectangle `[i..bottomRow, j..rightCol]` as visited (`0`) so subsequent scans do not double-count cells in the same component.
6. Return all discovered component bounding boxes.

Time Complexity: O(m * n) where m = land.length and n = land[0].length (each cell is visited and cleared at most twice)
Space Complexity: O(1) auxiliary space (excluding output list/array; mutates grid in-place to track visited cells)
*/

import java.util.*;

class FindAllGroupsOfFarmland 
{
    public static int[][] findFarmland(int[][] land) 
    {
        List<int[]> groups = new ArrayList<>();
        int rows = land.length;
        int cols = land[0].length;

        for (int i = 0; i < rows; i++) 
        {
            for (int j = 0; j < cols; j++) 
            {
                if (land[i][j] == 1) 
                {
                    int bottomRow = i;
                    int rightCol = j;

                    while (bottomRow + 1 < rows && land[bottomRow + 1][j] == 1) 
                    {
                        bottomRow++;
                    }

                    while (rightCol + 1 < cols && land[i][rightCol + 1] == 1) 
                    {
                        rightCol++;
                    }

                    groups.add(new int[] {i, j, bottomRow, rightCol});

                    for (int r = i; r <= bottomRow; r++) 
                    {
                        for (int c = j; c <= rightCol; c++) 
                        {
                            land[r][c] = 0;
                        }
                    }
                }
            }
        }

        return groups.toArray(new int[groups.size()][]);
    }

    public static void main(String[] args) 
    {
        int[][] land1 = {{1, 0, 0}, {0, 1, 1}, {0, 1, 1}};
        System.out.println("Output 1: " + Arrays.deepToString(findFarmland(land1)));
        // Expected: [[0, 0, 0, 0], [1, 1, 2, 2]]

        int[][] land2 = {{1, 1}, {1, 1}};
        System.out.println("Output 2: " + Arrays.deepToString(findFarmland(land2)));
        // Expected: [[0, 0, 1, 1]]

        int[][] land3 = {{0}};
        System.out.println("Output 3: " + Arrays.deepToString(findFarmland(land3)));
        // Expected: []
    }
}
