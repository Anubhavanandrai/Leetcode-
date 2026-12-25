class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        int[][] matrix = new int[n + 1][n + 1];

        for (int[] edge : times) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            matrix[u][v] = w + 1;
        }

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        dist[k] = 0;
        pq.offer(new int[]{0, k});

        while (!pq.isEmpty()) {

            int[] current = pq.poll();

            int distance = current[0];
            int node = current[1];

            if (distance > dist[node]) {
                continue;
            }

            for (int i = 1; i <= n; i++) {

                if (matrix[node][i] != 0) {

                    int newDist = distance + matrix[node][i] - 1;

                    if (newDist < dist[i]) {

                        dist[i] = newDist;
                        pq.offer(new int[]{newDist, i});
                    }
                }
            }
        }

        int max = 0;

        for (int i = 1; i <= n; i++) {

            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }

            max = Math.max(max, dist[i]);
        }

        return max;
    }
}