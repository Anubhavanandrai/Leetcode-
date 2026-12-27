class Solution {
    public int BFS(int[][] grid, boolean[][] visited, Queue<int[]> q, int[] dr, int[] dc, int area) {
        while (q.size() > 0) {
            int[] now = q.poll();
            int r = now[0];
            int c = now[1];
            for (int i = 0; i < 4; i++) {
                int newrow = r + dr[i];
                int newcol = c + dc[i];
                if (newrow < 0 || newcol < 0 || newrow >= grid.length || newcol >= grid[0].length) {
                    continue;
                }
                // Fix 1: Changed '1' to 1
                if (visited[newrow][newcol] == false && grid[newrow][newcol] == 1) {
                    visited[newrow][newcol] = true;
                    area++;
                    q.offer(new int[]{newrow, newcol});
                }
            }
        }
        return area;
    }

    public int maxAreaOfIsland(int[][] grid) {
        int row = grid.length;
        int column = grid[0].length;
        int Maxarea = 0;

        Queue<int[]> q = new ArrayDeque<>();
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        boolean[][] visited = new boolean[row][column];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                if (visited[i][j] == true) {
                    continue;
                }

                if (grid[i][j] == 1) {
                    int area = 1;
                    q.offer(new int[]{i, j});
                    visited[i][j] = true;
                    int newarea = BFS(grid, visited, q, dr, dc, area);
                    Maxarea = Math.max(newarea, Maxarea);
                }
            }
        }
        return Maxarea;
    }
}
