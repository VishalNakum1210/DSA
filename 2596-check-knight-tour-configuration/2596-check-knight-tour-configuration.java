class Solution {
    public boolean checkValidGrid(int[][] grid) {
        return get(grid,grid.length, 0, 0, 0);
    }
    public boolean get(int[][] m, int n, int i, int j, int val){
        if(m[i][j] != val) return false;
        if(m[i][j] == n*n-1) return true;
        if(i-2 >= 0 && j-1 >= 0 && get(m, n, i-2, j-1, val+1)) return true;
        if(i-2 >= 0 && j+1 < n && get(m, n, i-2, j+1, val+1)) return true;
        if(i-1 >= 0 && j+2 < n && get(m, n, i-1, j+2, val+1)) return true;
        if(i+1 < n && j+2 < n && get(m, n, i+1, j+2, val+1)) return true;
        if(i+2 < n && j-1 >= 0 && get(m, n, i+2, j-1, val+1)) return true;
        if(i+2 < n && j+1 < n && get(m, n, i+2, j+1, val+1)) return true;
        if(i-1 >= 0 && j-2 >= 0 && get(m, n, i-1, j-2, val+1)) return true;
        if(i+1 < n && j-2 >= 0 && get(m, n, i+1, j-2, val+1)) return true;
        return false;
    }
}