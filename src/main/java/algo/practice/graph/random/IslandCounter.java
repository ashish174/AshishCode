package algo.practice.graph.random;

import java.util.Queue;
import java.util.ArrayDeque;

/**
 *
 * Given a 2D grid where '1' represents land and '0' represents water, count and return the number of islands.
 * An island is formed by connecting adjacent lands horizontally or vertically and is surrounded by water.
 * You may assume water is surrounding the grid (i.e., all the edges are water).
 *
 * Input: grid = [
 *     ["0","1","1","1","0"],
 *     ["0","1","0","1","0"],
 *     ["1","1","0","0","0"],
 *     ["0","0","0","0","0"]
 *   ]
 * Output: 1
 *
 *
 * Input: grid = [
 *     ["1","1","0","0","1"],
 *     ["1","1","0","0","1"],
 *     ["0","0","1","0","0"],
 *     ["0","0","0","1","1"]
 *   ]
 * Output: 4
 *
 *
 * Note: Below solution use (m x n) space for storing visited.
 * Otherwise you can just mark the visited 1's as 0 to ensure we don't revisit them. This will avoid extra mxn space.
 *
 *
 *      * Another solution is direction base
 *      * private static final int[][] directions = {{1, 0}, {-1, 0},
 *      *                                                {0, 1}, {0, -1}};
 *      *
 *      * for (int[] dir : directions) {
 *      *   dfs(grid, r + dir[0], c + dir[1]);
 *      * }
 *      *
 *      *
 * Approach:
 * - Traverse each cell in the grid. When a '1' (land) is encountered, increment the island count and use DFS to mark all connected '1's as visited.
 * - DFS explores all four directions (up, down, left, right) and marks visited '1'(land) as '0' (water) to avoid revisiting.
 * - The process ensures each island is counted exactly once.
 * - Time complexity: O(m * n) for m rows and n columns; each cell is visited at most once.
 * - This approach avoids extra space for visited flag by modifying the input grid directly.
 */
public class IslandCounter {

    // Move up, down, left, or right. Diagonals do not connect islands.
    private static final int[][] DIRECTIONS = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };

    public int numIslandsUsingBFS(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        int rows = grid.length;
        int cols = grid[0].length;
        int islands = 0;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (grid[row][col] == '1') {
                    // BFS marks all land in this island so the scan counts it only once.
                    islands++;
                    bfs(grid, row, col, rows, cols);
                }
            }
        }

        return islands;
    }

    private void bfs(char[][] grid, int startRow, int startCol, int rows, int cols) {
        Queue<int[]> queue = new ArrayDeque<>();

        // Modify the input grid to track visited cells as they enter the queue.
        // In case you dont want to modify current grid, then you have to keep separate visited[][]
        grid[startRow][startCol] = '0';
        queue.add(new int[]{startRow, startCol});

        while (!queue.isEmpty()) {
            int[] cell = queue.remove();
            //cover all 4 direction: E, W, N, S
            for (int[] direction : DIRECTIONS) {
                int nextRow = cell[0] + direction[0];
                int nextCol = cell[1] + direction[1];

                // Check bounds before reading the neighboring cell.
                if (nextRow >= 0 && nextRow < rows
                        && nextCol >= 0 && nextCol < cols
                        && grid[nextRow][nextCol] == '1') {
                    // Mark on enqueue so another neighbor cannot queue this cell again.
                    grid[nextRow][nextCol] = '0';
                    queue.add(new int[]{nextRow, nextCol});
                }
            }
        }
    }


    public int numIslandsUsingDFS(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        int islands = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    islands++;
                    dfs(grid, i, j);
                }
            }
        }

        return islands;
    }

    private void dfs(char[][] grid, int i, int j) {
        // Boundary checks and base case(!=1 i.e. exclude zero)
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || grid[i][j] != '1') {
            return;
        }

        // Mark as visited by changing '1' to '0'
        grid[i][j] = '0';

        // Explore all 4 directions
        dfs(grid, i - 1, j); // up
        dfs(grid, i + 1, j); // down
        dfs(grid, i, j - 1); // left
        dfs(grid, i, j + 1); // right
  }

    /*public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        int[][] visited = new int[grid.length][grid[0].length];
        int islandCount = 0;
        for(int i = 0; i < grid.length; i++) {
            for(int j=0; j < grid[0].length; j++) {
                if(grid[i][j]=='1' && visited[i][j]==0) {
                    islandCount += 1;
                    dfs(i, j, grid, visited);
                }
            }
        }
        return islandCount;
    }

    void dfs(int i, int j, char[][] grid, int[][] visited){
        if(grid[i][j]=='1' && visited[i][j]==0) {
            visited[i][j] = 1;
            //check left
            if(j-1 >=0 && grid[i][j-1] == '1'){
                dfs(i, j-1, grid, visited);
            }
            //check right
            if(j+1 < grid[0].length && grid[i][j+1] == '1'){
                dfs(i, j+1, grid, visited);
            }
            //check up
            if(i-1 >=0  && grid[i-1][j] == '1') {
                dfs(i-1, j, grid, visited);
            }
            //checkdown
            if(i+1 < grid.length  && grid[i+1][j] == '1') {
                dfs(i+1, j, grid, visited);
            }

        }
    }*/
}
