class Solution {
    public int BFS(int[][] grid, boolean[][] visited, Queue<int[]> q, int[] dr, int[] dc, int area) {
        int row = grid.length;
        int column = grid[0].length;
        while (q.size() > 0) {
            int size = q.size();
            for (int k = 0; k < size; k++) {
                int[] now = q.poll();
                int r = now[0];
                int c = now[1];
                if (r == row - 1 && c == column - 1) {
                    return area;
                }
                for (int i = 0; i < 8; i++) {
                    int newrow = r + dr[i];
                    int newcol = c + dc[i];
                    if (newrow < 0 || newcol < 0 || newrow >= grid.length || newcol >= grid[0].length) {
                        continue;
                    }
                    if (visited[newrow][newcol] == false && grid[newrow][newcol] == 0) {
                        visited[newrow][newcol] = true;
                        q.offer(new int[]{newrow, newcol});
                    }
                }
            }
            area++;
        }
        return -1;
    }

    public int shortestPathBinaryMatrix(int[][] grid) {
        int row = grid.length;
        int column = grid[0].length;
        if (grid[0][0] == 1 || grid[row - 1][column - 1] == 1) {
            return -1;
        }
        Queue<int[]> q = new ArrayDeque<>();
        int[] dr = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dc = {-1, 0, 1, -1, 1, -1, 0, 1};
        boolean[][] visited = new boolean[row][column];
        int area = 1;
        q.offer(new int[]{0, 0});
        visited[0][0] = true;
        return BFS(grid, visited, q, dr, dc, area);
    }
}
