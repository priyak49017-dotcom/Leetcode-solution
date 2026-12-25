class Solution {
    public boolean squareIsWhite(String coordinates) {
        int row=coordinates.charAt(0)-'a';
        int col=coordinates.charAt(1)-'1';
        int sum=row+col;
        if(sum % 2 == 0){
            return false;
        }
        return true;
        
    }
}