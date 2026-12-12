class Solution {

    private void Subset(int[] num,int indx, int len,List<Integer> ls,List<List<Integer>> result)
    {
     if(indx>=len)
     {
        result.add(new ArrayList<>(ls));
        return ;
     }
     
    ls.add(num[indx]);
    Subset(num,indx+1,len,ls,result);
    ls.remove(ls.size()-1);
    Subset(num,indx+1,len,ls,result);

    }
    
    public List<List<Integer>> subsets(int[] nums)
     {    
      int len=nums.length;
      int index=0;
      List<List<Integer>> result= new ArrayList<>();
      List<Integer> ls= new ArrayList<>();
      Subset(nums,index,len,ls,result);  
      return result;
    }
}