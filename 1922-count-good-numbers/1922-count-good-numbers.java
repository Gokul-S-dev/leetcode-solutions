class Solution {
    private static final int MOD = 1_000_000_007;
    public long pow(long x,long n){
        long ans=1;
        long nn = n;
         x %= MOD;
        while(nn>0){
            if(nn%2==1){
                ans=(ans*x)%MOD;
                nn=nn-1;
            }else{
                x=(x*x)%MOD;
                nn=nn/2;
            }
        }

        return ans;

    }
    public int countGoodNumbers(long n) {
        long odd = n/2;
        long even = n/2 + n%2;
        return (int)((pow(5,even)*pow(4,odd))%MOD);
        
    }
}