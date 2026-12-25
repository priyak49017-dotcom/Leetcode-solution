class Solution {
    public boolean squareIsWhite(String coordinates) {
        int row=coordinates.charAt(0)-'a';
       // String s=coordinates.charAt(1);
        int col = Integer.parseInt(String.valueOf(coordinates.charAt(1)));
        int sum=row+col;
        if(sum % 2 == 0){
            return true;
        }
        return false;
        
    }
}