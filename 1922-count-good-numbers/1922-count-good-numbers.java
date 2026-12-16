class Solution {
    long MOD = 1000000007;

    public long pow(long a, long b) {
        if (b == 0) return 1;
        long half = pow(a, b / 2);
        long res = (half * half) % MOD;
        if (b % 2 != 0) {
            res = (res * a) % MOD;
        }
        return res;
    }

    public int countGoodNumbers(long n) {
        long e = pow(5, (n + 1) / 2);
        long o = pow(4, n / 2);
        return (int) ((e * o) % MOD);
    }
}
