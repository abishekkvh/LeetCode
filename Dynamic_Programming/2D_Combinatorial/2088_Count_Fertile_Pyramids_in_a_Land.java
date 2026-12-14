/*
Problem: Count Fertile Pyramids in a Land (LeetCode 2088)
Category: Dynamic Programming / 2D Grid DP
Difficulty: Hard

Description:
A farmer has a rectangular grid of land with m rows and n columns that can be divided into unit cells.
Each cell is either fertile (represented by a 1) or barren (represented by a 0).
All cells outside the grid are considered barren.
A pyramidal plot of land (or inverse pyramidal plot) has a height >= 2 and consists of rows expanding symmetrically by 1 cell on each side per row.
Return the total number of pyramidal and inverse pyramidal plots that can be found in grid.

Approach:
2D Grid Dynamic Programming with Vertical Reflection:
1. Inverse Pyramids (apex pointing downward at (i, j)):
   - Let `dp[i][j]` be the maximum height of an inverse pyramid whose bottom apex is at `(i, j)`.
   - If `dp[i][j] == 1` and the cell directly above (`dp[i - 1][j]`) is fertile (`>= 1`):
     `dp[i][j] = min(dp[i - 1][j - 1], dp[i - 1][j + 1]) + 1`.
   - Any pyramid of height `H >= 2` centered at `(i, j)` yields `H - 1` valid inverse pyramidal plots (`dp[i][j] - 1`).
2. Upright Pyramids:
   - Vertically reverse a clone of the grid (`gridReversedCopy[i] = grid[m - 1 - i].clone()`).
   - Running the exact same inverse pyramid DP transition on the flipped grid counts all upright pyramids.
3. Sum counts across both passes (cloning both grids preserves caller input).

Time Complexity: O(m * n) where m = grid.length and n = grid[0].length
Space Complexity: O(m * n) for the cloned DP grids
*/

class CountFertilePyramids 
{
    public static int countPyramids(int[][] grid) 
    {
        int n = grid.length;
        int m = grid[0].length;

        int[][] forwardCopy = new int[n][m];
        int[][] reversedCopy = new int[n][m];

        for (int i = 0; i < n; i++) 
        {
            forwardCopy[i] = grid[i].clone();
            reversedCopy[i] = grid[n - i - 1].clone();
        }

        return countInvertedGrid(forwardCopy) + countInvertedGrid(reversedCopy);
    }

    private static int countInvertedGrid(int[][] dp) 
    {
        int count = 0;

        for (int i = 1; i < dp.length; i++) 
        {
            for (int j = 1; j < dp[0].length - 1; j++) 
            {
                if (dp[i][j] == 1 && dp[i - 1][j] >= 1) 
                {
                    dp[i][j] = Math.min(dp[i - 1][j - 1], dp[i - 1][j + 1]) + 1;
                    count += (dp[i][j] - 1);
                }
            }
        }

        return count;
    }

    public static void main(String[] args) 
    {
        int[][] grid1 = {
            {0, 1, 1, 0},
            {1, 1, 1, 1}
        };
        System.out.println("Output 1: " + countPyramids(grid1)); // Expected: 2

        int[][] grid2 = {
            {1, 1, 1},
            {1, 1, 1}
        };
        System.out.println("Output 2: " + countPyramids(grid2)); // Expected: 2

        int[][] grid3 = {
            {1, 1, 1, 1, 0},
            {1, 1, 1, 1, 1},
            {1, 1, 1, 1, 1},
            {0, 1, 0, 0, 1}
        };
        System.out.println("Output 3: " + countPyramids(grid3)); // Expected: 13
    }
}
