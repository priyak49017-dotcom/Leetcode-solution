class Solution {
    public boolean checkTwoChessboards(String coordinate1, String coordinate2) {
        int row1=coordinate1.charAt(0)-'a';
        int col1=coordinate1.charAt(1)-'1';
        int row2=coordinate2.charAt(0)-'a';
        int col2=coordinate2.charAt(1)-'1';
        int s=row1+col1;
        int r=row2+col2;
        if(s%2  == r%2){
            return true;
        }
        return false;
    }
}