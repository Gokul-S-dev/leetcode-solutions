class Solution {
    public int countUnguarded(int m, int n,
                              int[][] guards, int[][] walls) {
        int[][] ans = new int[m][n];

        for(int i=0; i<guards.length; i++){
            int r = guards[i][0];
            int c = guards[i][1];
            ans[r][c] = -1;
        }

        for(int i=0; i<walls.length; i++){
            int r = walls[i][0];
            int c = walls[i][1];
            ans[r][c] = 1;
        }

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){

                if(ans[i][j] == -1){

                    // Right
                    for(int k=j+1; k<n; k++){
                        if(ans[i][k]==-1 || ans[i][k]==1)
                            break;

                        ans[i][k] = 2;
                    }

                    // Left
                    for(int k=j-1; k>=0; k--){
                        if(ans[i][k]==-1 || ans[i][k]==1)
                            break;

                        ans[i][k] = 2;
                    }

                    // Down
                    for(int k=i+1; k<m; k++){
                        if(ans[k][j]==-1 || ans[k][j]==1)
                            break;

                        ans[k][j] = 2;
                    }

                    // Up
                    for(int k=i-1; k>=0; k--){
                        if(ans[k][j]==-1 || ans[k][j]==1)
                            break;

                        ans[k][j] = 2;
                    }
                }
            }
        }

        int count = 0;

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(ans[i][j]==0){
                    count++;
                }
            }
        }

        return count;
    }
}