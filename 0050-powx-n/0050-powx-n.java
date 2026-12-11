class Solution {
    public double myPow(double x, int n) {
        if(n==0){
            return 1;
        }
        x=Math.pow(x,n);
        return x;
    }
}