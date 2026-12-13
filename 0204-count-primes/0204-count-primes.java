class Solution {
    public int countPrimes(int n) {
        int count=0;
           if (n <= 2) {
            return 0;
        }
        boolean[] prime = new boolean[n];
    
        java.util.Arrays.fill(prime,true);
        prime[0]=false;
        prime[1]=false;
        for(int i=2;i*i<n;i++){
            if(prime[i]){
                for(int j=i*i;j<n;j+=i){
                    prime[j]=false;
                }
            }
        }
        for(boolean i:prime){
            if(i==true){
                count++;
            }
        }
        
        return count;
        
    }
}