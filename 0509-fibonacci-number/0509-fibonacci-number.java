class Solution {
    static int solve(int n){
        if(n == 0 || n == 1) return n;
        return solve(n-2) + solve(n-1);
    }
    public int fib(int n) {
        return solve(n);
    }
}