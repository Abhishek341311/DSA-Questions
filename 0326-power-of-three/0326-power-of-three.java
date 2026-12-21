class Solution {
    public boolean isPowerOfThree(int n) {
        return fun(n, 1);    
    }

    public static boolean fun(int n, long pow){
        if(n == pow) return true;
        if(n < pow) return false;

        return fun(n, pow * 3);
    }


}