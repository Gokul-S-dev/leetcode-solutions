class Solution {
    public int[] findBall(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int arr[] = new int[n];

        for(int j=0;j<n;j++){
            int col = j;
            for(int i=0;i<m;i++){
                int next = col+grid[i][col];
                if(next <0|| next>=n || 
                grid[i][col] != grid[i][next]){
                    col=-1;
                    break;
                }
                col=next;
            }
           arr[j]=col; 
        }
        return arr;
        
    }
}