class Solution {
    public int total(int p, int c, int count){
        if(count <= 1){
            return c;
        }
        return total(c, c+p, --count);
    }
    public int climbStairs(int n) {
        if(n <= 2){
            return n;
        }
        return total(1,1,n);
    }
}