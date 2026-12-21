package algo.practice.graph.random;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * You are given a 2-D matrix board containing 'X' and 'O' characters.
 * If a continous, four-directionally connected group of 'O's is surrounded by 'X's, it is considered to be surrounded.
 * Change all surrounded regions of 'O's to 'X's and do so in-place by modifying the input board.
 *
 * Input: board = [
 *   ["X","X","X","X"],
 *   ["X","O","O","X"],
 *   ["X","O","O","X"],
 *   ["X","X","X","O"]
 * ]
 *
 * Output: [
 *   ["X","X","X","X"],
 *   ["X","X","X","X"],
 *   ["X","X","X","X"],
 *   ["X","X","X","O"]
 * ]
 *
 * Idea is to find all Os at the edges, and find all Os reachable for edge Os.
 * Instead of using extra space edgeReachable[][], you can mark edgeReachable 0s as #,
 * and all remaining 0s can be converted into X.
 *
 * Approach:
 * - To identify surrounded 'O' regions, first mark all 'O's connected to the border using DFS (starting from all edge 'O's).
 * - Any 'O' not marked as edge-reachable is truly surrounded and can be changed to 'X'.
 * - All edge-reachable 'O's remain unchanged.
 * - This prevents flipping 'O's connected directly or indirectly to the border.
 * - Time complexity: O(m * n), each cell is visited at most once.
 */
public class SurroundedRegions {
    private static final int[][] DIRECTIONS = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}};

    public void solveV1(char[][] board) {
        if (board == null || board.length == 0 || board[0].length == 0) {
            return;
        }

        int rows = board.length;
        int cols = board[0].length;

        // Start DFS from the left and right borders.
        for (int row = 0; row < rows; row++) {
            dfsV1(row, 0, board);
            dfsV1(row, cols - 1, board);
        }

        // Start DFS from the top and bottom borders.
        for (int col = 0; col < cols; col++) {
            dfsV1(0, col, board);
            dfsV1(rows - 1, col, board);
        }

        // Flip surrounded cells and restore border-connected cells.
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                //Convert surrounded 0 -> X
                if (board[row][col] == 'O') {
                    board[row][col] = 'X';
                //Restore Non-surrounded 0
                } else if (board[row][col] == '#') {
                    board[row][col] = 'O';
                }
            }
        }
    }

    private void dfsV1(int row, int col, char[][] board) {
        // Check bounds first. Only an unvisited 'O' can reach the marking step.
        if (row < 0 || row >= board.length
                || col < 0 || col >= board[0].length
                || board[row][col] != 'O') {
            return;
        }

        // Mark before recursing so future calls skip this cell.
        board[row][col] = '#';

        //Traverse 4 directions
        for (int[] direction : DIRECTIONS) {
            dfsV1(row + direction[0], col + direction[1], board);
        }
    }



    public void solve(char[][] board) {
        if(board==null || board.length==0 || board[0].length==0){
            return;
        }
        int ROWS = board.length;
        int COLUMNS = board[0].length;
        // Matrix to mark 'O's connected to the border (i.e., not surrounded)
        // Alternatively, you can mark edgeReachable 0 to #, then you dont need this extra [][] space
        boolean[][] edgeReachable = new boolean[ROWS][COLUMNS];
        // find Os at first and last column
        for(int r=0; r < ROWS; r++) {
            if(board[r][0]=='O'){
                //if edge O is found, find all connected Os
                dfs(r, 0, board, edgeReachable);
            }
            if(board[r][COLUMNS-1]=='O'){
                //if edge O is found, find all connected Os
                dfs(r, COLUMNS-1, board, edgeReachable);
            }
        }

        // find Os at first and last row
        for(int c=0; c < COLUMNS; c++) {
            if(board[0][c]=='O'){
                //if edge O is found, find all connected Os
                dfs(0, c, board, edgeReachable);
            }
            if(board[ROWS-1][c]=='O'){
                //if edge O is found, find all connected Os
                dfs(ROWS-1, c, board, edgeReachable);
            }
        }


        // STEP 2: Flip all unmarked 'O's (not connected to border) to 'X'
        for(int r=0; r<ROWS; r++){
            for(int c=0; c < COLUMNS; c++){
                // If this 'O' was not marked as edge-reachable, it is completely surrounded
                if(board[r][c]=='O' && !edgeReachable[r][c]){
                    board[r][c] = 'X';
                }
            }
        }

    }

    // dfs to find all 0s reachable from edge 0s
    void dfs(int r, int c,  char[][] board, boolean[][] edgeReachable){
        edgeReachable[r][c] = true;
        for(int[] dir : DIRECTIONS) {
            int nextRow = r + dir[0];
            int nextColumn = c + dir[1];
            // check boundaries
            if(nextRow<0 || nextRow >= board.length || nextColumn <0 || nextColumn >= board[0].length){
                continue;
            }
            //if neighbour has O and is not already visited
            if(board[nextRow][nextColumn]=='O' && !edgeReachable[nextRow][nextColumn]){
                dfs(nextRow, nextColumn, board, edgeReachable);
            }
        }

    }

    public void solveV2(char[][] board) {
        if (board == null || board.length == 0 || board[0].length == 0) {
            return;
        }

        int rows = board.length;
        int cols = board[0].length;
        Queue<int[]> queue = new ArrayDeque<>();

        // Add all border 'O' cells to the same queue.
        for (int row = 0; row < rows; row++) {
            enqueueIfOpen(board, row, 0, queue);
            enqueueIfOpen(board, row, cols - 1, queue);
        }

        for (int col = 0; col < cols; col++) {
            enqueueIfOpen(board, 0, col, queue);
            enqueueIfOpen(board, rows - 1, col, queue);
        }

        bfs(board, queue);

        // Flip surrounded cells and restore border-connected cells.
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (board[row][col] == 'O') {
                    board[row][col] = 'X';
                } else if (board[row][col] == '#') {
                    board[row][col] = 'O';
                }
            }
        }
    }

    private void bfs(char[][] board, Queue<int[]> queue) {
        int rows = board.length;
        int cols = board[0].length;

        // Expand from the border through four-directionally connected 'O' cells.
        while (!queue.isEmpty()) {
            int[] cell = queue.remove();

            for (int[] direction : DIRECTIONS) {
                int nextRow = cell[0] + direction[0];
                int nextCol = cell[1] + direction[1];

                if (nextRow >= 0 && nextRow < rows
                        && nextCol >= 0 && nextCol < cols) {
                    enqueueIfOpen(board, nextRow, nextCol, queue);
                }
            }
        }
    }

    private void enqueueIfOpen(char[][] board, int row, int col,
                               Queue<int[]> queue) {
        if (board[row][col] == 'O') {
            // Mark on enqueue so each cell enters the queue at most once.
            board[row][col] = '#';
            queue.add(new int[]{row, col});
        }
    }
}
