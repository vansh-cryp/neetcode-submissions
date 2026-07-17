class Solution {
    public boolean isValidSudoku(char[][] board) {
        int row = board.length;
        int col = board[0].length;
        for(int i = 0; i < row;i++){
            for(int j = 0; j < col;j++){
                if(board[i][j] != '.' ){
                    if(!isValid(board[i][j],i,j,board)){
                        return false;
                    }
                }
            }
        }
        return true;
    }
    private boolean isValid(char val,int row , int col,char[][] board){
        for(int i = 0; i < board.length;i++){
            if(i != row && val == board[i][col]){
                return false;
            }
        }
        for(int i = 0; i < board[0].length;i++){
            if( i != col && val == board[row][i]){
                return false;
            }
        }
        int rowS = (row/3)*3;
        int colS = (col/3)*3;
        for(int i = rowS; i < rowS+3;i++){
            for(int j = colS;j < colS+3;j++){
                if ((i != row || j != col) && board[i][j] == val) {
                    return false;
                }
            }
        }
        return true;
    }
}
