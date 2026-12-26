class Solution {

    public void Finish(int start, ArrayList<List<Integer>> ls, ArrayList<Integer> ans, Queue<Integer> queue, int[] degree)
    {
       while(queue.size()>0)
       {

       int x=queue.poll();
       ans.add(x);
       
       for(int l:ls.get(x))
       {
            degree[l]--;

         if(degree[l] == 0)
            {
                queue.offer(l);
            }
       }
       
       } 
    }

    public boolean canFinish(int numCourses, int[][] prerequisites)
    {
        ArrayList<List<Integer>> ls = new ArrayList<>();

        int[] degree = new int[numCourses];
        ArrayList<Integer> ans = new ArrayList<>();
        Queue<Integer> queue = new ArrayDeque<>();

        for(int i = 0; i < numCourses; i++)
        {
            ls.add(new ArrayList<Integer>());
        }

        for(int[] a : prerequisites)
        {
            int u = a[0];
            int v = a[1];

            ls.get(v).add(u);
        }

        for(int i = 0; i < ls.size(); i++)
        {
            for(int x : ls.get(i))
            {
                degree[x]++;
            }
        }

        for(int i = 0; i < degree.length; i++)
        {
            if(degree[i] == 0)
            {
                queue.offer(i);
            }
        }

        Finish(0, ls, ans, queue ,degree);

        if(numCourses == ans.size())
        {
            return true;
        }

        return false;
    }
}