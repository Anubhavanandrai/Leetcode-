class Solution {

    private void Subset(int[] num,int indx, int len,int k,List<Integer> ls,List<List<Integer>> result)
    {

     if(ls.size()==k)
     {
        result.add(new ArrayList<>(ls));
        return ;
     }   
     if(indx>=len)
     {
        if(ls.size()==k)
        {
          result.add(new ArrayList<>(ls));
      
        }
          return ;
     }
     
     
     
    ls.add(num[indx]);
    Subset(num,indx+1,len,k,ls,result);
    ls.remove(ls.size()-1);
    Subset(num,indx+1,len,k,ls,result);

    }

    public List<List<Integer>> combine(int n, int k) {
        
        int[] nums=new int[n];
        for(int i=0;i<n;i++)
        {
           nums[i]=i+1;
        }

      int index=0;
      List<List<Integer>> result= new ArrayList<>();
      List<Integer> ls= new ArrayList<>();
      Subset(nums,index,n,k,ls,result);  
      return result;
    }
}