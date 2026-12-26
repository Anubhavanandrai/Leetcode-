class Solution {
    public int[] loudAndRich(int[][] richer, int[] quiet) {

        int n = quiet.length;

        ArrayList<List<Integer>> ls = new ArrayList<>();
        int[] degree = new int[n];
        int[] ans = new int[n];

        Queue<Integer> queue = new ArrayDeque<>();

        for(int i = 0; i < n; i++)
        {
            ls.add(new ArrayList<>());
            ans[i] = i;
        }

        // Create directed graph
        for(int[] a : richer)
        {
            int u = a[0];
            int v = a[1];

            ls.get(u).add(v);
            degree[v]++;
        }

        // Insert vertices having zero indegree
        for(int i = 0; i < n; i++)
        {
            if(degree[i] == 0)
            {
                queue.offer(i);
            }
        }

        // Kahn's Algorithm
        while(queue.size() > 0)
        {
            int x = queue.poll();

            for(int y : ls.get(x))
            {
                if(quiet[ans[x]] < quiet[ans[y]])
                {
                    ans[y] = ans[x];
                }

                degree[y]--;

                if(degree[y] == 0)
                {
                    queue.offer(y);
                }
            }
        }

        return ans;
    }
}