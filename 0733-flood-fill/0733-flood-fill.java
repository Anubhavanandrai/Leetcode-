class Solution {

    public int[][] floodFill(int[][] image, int sr, int sc, int color)
    {
        int originalColor = image[sr][sc];

        Queue<int[]> q = new ArrayDeque<>();

        boolean[][] visited =
            new boolean[image.length][image[0].length];

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        q.offer(new int[]{sr, sc});
        visited[sr][sc] = true;

        while (!q.isEmpty())
        {
            int[] cell = q.poll();

            int row = cell[0];
            int col = cell[1];

            image[row][col] = color;

            for (int i = 0; i < 4; i++)
            {
                int nr = row + dr[i];
                int nc = col + dc[i];

                if (nr < 0 || nc < 0 ||
                    nr >= image.length ||
                    nc >= image[0].length)
                {
                    continue;
                }

                if (visited[nr][nc] == false &&
                    image[nr][nc] == originalColor)
                {
                    q.offer(new int[]{nr, nc});
                    visited[nr][nc] = true;
                }
            }
        }

        return image;
    }
}