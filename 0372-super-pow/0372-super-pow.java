class Solution {
    private static int MOD=1337;
    public long pow(long x,long n){
        long ans =1;
        long nn = n;
        x%=MOD;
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
    public int superPow(int a, int[] b) {
        if(a==1){
            return 1;
        }
         long ans = 1;
        for (int digit : b) {
            ans = (pow(ans, 10) * pow(a, digit)) % MOD;
        }
        return (int) ans;
        
    }
}