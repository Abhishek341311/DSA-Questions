class Solution {
    public double myPow(double x, int n) {
        
        long N = Math.abs((long)n);
        double ans = fun(x,N);

        return n < 0 ? 1/ans : ans;
    }
    public double fun(double x, long n){

        if(n == 0) return 1;

        double half = fun(x, n / 2);

        if(n % 2 == 0) return half * half;
        else return x * half * half; 
    }
}