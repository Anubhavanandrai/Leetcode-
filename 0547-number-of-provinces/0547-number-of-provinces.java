class Solution {

    static void BFS(int[][] isConnected, Queue<Integer> q, boolean[] arr)
    {
        while(q.size() > 0)
        {
            int val = q.poll();

            for(int i = 0; i < isConnected[val-1].length; i++)
            {
                if(isConnected[val-1][i] == 1 && arr[i+1] == false)
                {
                    q.offer(i+1);
                    arr[i+1] = true;
                }
            }
        }
    }

    public int findCircleNum(int[][] isConnected) {

        Queue<Integer> q = new LinkedList<>();

        boolean[] arr = new boolean[isConnected.length+1];
        arr[0] = true;

        int count = 0;

        for(int i = 1; i <= isConnected.length; i++)
        {
            if(arr[i] == false)
            {
                q.offer(i);
                count++;
                arr[i] = true;

                BFS(isConnected, q, arr);
            }
        }

        return count;
    }
}