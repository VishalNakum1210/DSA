class Solution {
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> combinationSum3(int k, int n) {
        get(k, n, new ArrayList<>(), 0, 1);
        return res;
    }
    public void get(int k, int n, List<Integer> temp, int sum, int count){
        if(temp.size() == k){
            if(sum == n){
                res.add(new ArrayList<>(temp));
            }
            return;
        }

        for(int i = count; i <= 9; i++){
            if(sum + i > n){
                break;
            }
            temp.add(i);
            get(k,n,temp, sum+i, i+1);
            temp.remove(temp.size() - 1);
        }
    }
}