class Solution {
    
    private void BFS(List<List<Integer>> rooms,Queue<Integer> queue,boolean[] arr)
    {
       while(queue.size()>0)
       {
        int rem= queue.poll();
        arr[rem]=true;

        for(int j=0;j<rooms.get(rem).size();j++)
        {   
            int val=rooms.get(rem).get(j);
            if(arr[val]==false)
            {
               queue.offer(val);
            }
            
        }
       }

    }

    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        
        boolean[] arr= new boolean[rooms.size()];
        Queue<Integer> queue = new ArrayDeque<>();
        
        for(int i=0;i<rooms.get(0).size();i++)
        {
            arr[0]=true;
            queue.offer(rooms.get(0).get(i));
        }

        BFS(rooms,queue,arr);
         
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==false)
            {
                return false;
            }
        }
        return true;

    }
}