
import java.util.*;

class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> all = new ArrayList<>();
        find(1, n, k, new ArrayList<>(), all);
        return all;
    }

    private void find(int start, int n, int k, List<Integer> cur, List<List<Integer>> all) {
        if (cur.size() == k) {
            all.add(new ArrayList<>(cur));
            return;
        }

       
        int need = k - cur.size();
        for (int i = start; i <= n - need + 1; i++) {
            cur.add(i);
            find(i + 1, n, k, cur, all);
            cur.remove(cur.size() - 1);
        }
    }
}
