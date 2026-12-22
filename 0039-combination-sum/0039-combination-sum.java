class Solution {
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        get(candidates, 0, target, new ArrayList<>(), 0);
        return res;
    }
    public void get(int[] c, int i, int t, List<Integer> cur, int sum){
        if(sum == t){
            res.add(new ArrayList<>(cur));
            return;
        }
        if(sum > t || i >= c.length) return;

        cur.add(c[i]);
        get(c, i, t, cur, sum+c[i]);
        cur.remove(cur.size() - 1);
        get(c, i+1, t, cur, sum);
    }
}