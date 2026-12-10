
import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> all = new ArrayList<>();
        Arrays.sort(candidates); 
        find(candidates, target, 0, new ArrayList<>(), all);
        return all;
    }

    private void find(int[] nums, int rem, int idx, List<Integer> cur, List<List<Integer>> all) {
        if (rem == 0) {
            all.add(new ArrayList<>(cur));
            return;
        }

        for (int k = idx; k < nums.length; k++) {
           
            if (k > idx && nums[k] == nums[k - 1]) {
                continue;
            }
            
            if (nums[k] > rem) {
                break;
            }

            cur.add(nums[k]);
            find(nums, rem - nums[k], k + 1, cur, all); 
            cur.remove(cur.size() - 1);
        }
    }
}
