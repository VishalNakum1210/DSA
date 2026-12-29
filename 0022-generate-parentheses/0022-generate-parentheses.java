class Solution {
    ArrayList<String> res = new ArrayList<>();
    public List<String> generateParenthesis(int n) {
        get(n, "", 0, 0);
        return res;
    }
    public void get(int n, String s, int c1, int c2){
        if(c1 == c2 && c1 == n){
            res.add(s);
            return;
        }
        if(c2 > c1 || c1 > n){
            return;
        }
        get(n, s+"(", c1+1, c2);
        get(n, s+")", c1, c2+1);
    }
}