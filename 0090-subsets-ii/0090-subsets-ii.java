class Solution {
      
     public void Subset(int[] nums,int indx,int len,List<Integer> ls,List<List<Integer>> result)
     {
         if(indx==nums.length)
         {
            result.add(new ArrayList(ls));
            return ;
         }

    
         ls.add(nums[indx]);
         Subset(nums, indx + 1, len, ls, result);

         ls.remove(ls.size() - 1);
         while(indx + 1 < nums.length &&
      nums[indx] == nums[indx + 1])
{
    indx++;
}

         Subset(nums, indx + 1, len, ls, result);

     }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        
        int index=0;
        int len= nums.length;
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> ls = new ArrayList<>();

        Arrays.sort(nums);
        Subset(nums,index,len,ls,result);
        return result;
    }
}