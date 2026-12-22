class Solution {
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
    get(nums, new ArrayList<>(), 0);
    return res;
    }
    public void get(int[] nums, List<Integer> cur, int i) {
        if (i == nums.length) {
        res.add(new ArrayList<>(cur));
        return;
        }
        get(nums, cur, i + 1);
        cur.add(nums[i]);
        get(nums, cur, i + 1);
        cur.remove(cur.size() - 1);
    }
}