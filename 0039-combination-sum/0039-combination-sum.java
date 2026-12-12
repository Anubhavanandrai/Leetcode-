class Solution {
    private void ValidCombination(int[] num, int indx, int len, int target, List<Integer> ls, List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(ls));
            return;
        }
        if (indx == len || target < 0) {
            return;
        }

       
        ls.add(num[indx]);
        ValidCombination(num, indx, len, target - num[indx], ls, result);
        ls.remove(ls.size() - 1);

       
        ValidCombination(num, indx + 1, len, target, ls, result);
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        ValidCombination(candidates, 0, candidates.length, target, new ArrayList<>(), result);
        return result;
    }
}
