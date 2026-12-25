class Solution {
    public boolean canMakeSquare(char[][] grid) {
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                int a=grid[i][j];
                int b=grid[i][j+1];
                int c=grid[i+1][j];
                int d=grid[i+1][j+1];
                if(a==b && b==c || a==b && b==d || a==c&& c==d || b==d && d==c){
                    return true;
                }
            }
        }
            return false;
        
        
    }
}