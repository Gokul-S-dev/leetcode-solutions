class Solution {
    public boolean isSafe(int row,int col,int n, char[][]board){

        // upper diagonal 
        int i=row-1;
        int j=col-1;
        while(i>=0 && j>=0){
            if(board[i][j]=='Q'){
                return false;
            }
            i--;
            j--;
        }

          i=row-1;
        while( i>=0){
            if(board[i][col]=='Q'){
                return false;
            }
             i--;
        }
    i = row - 1;
    j = col + 1;

    while (i >= 0 && j < n) {
        if (board[i][j] == 'Q') {
            return false;
        }
        i--;
        j++;
    }

        return true;
        



    }
    public void backtrack(int row,int n, char[][] board,List<List<String>> ans ){
        if(row==n){
            List<String> curr = new ArrayList<>();
            for(char[] r: board){
                curr.add(new String(r));
            }
            ans.add(curr);
            return;
        }

        for(int col=0;col<n;col++){
            if(isSafe(row,col,n,board)){
                board[row][col]='Q';
                backtrack(row+1,n,board,ans);
                board[row][col]='.';
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] board = new char [n][n];
        for(char[] rows:board){
            Arrays.fill(rows,'.');
        }
        backtrack(0,n,board,ans);
        return ans;
        
    }
}