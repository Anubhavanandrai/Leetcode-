class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int goal) {
        List<List<Integer>> all = new ArrayList<>();
        find(nums, goal, 0, new ArrayList<>(), all);
        return all;
    }

    private void find(int[] nums, int rem, int idx, List<Integer> cur, List<List<Integer>> all) {
        if (rem == 0) {
            all.add(new ArrayList<>(cur));
            return;
        }
        if (rem < 0) return;

        for (int k = idx; k < nums.length; k++) {
            cur.add(nums[k]);
            find(nums, rem - nums[k], k, cur, all);
            cur.remove(cur.size() - 1);
        }
    }
}
