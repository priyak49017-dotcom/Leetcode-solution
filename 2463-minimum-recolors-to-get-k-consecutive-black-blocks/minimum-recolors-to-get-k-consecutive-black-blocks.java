class Solution {
    public int minimumRecolors(String blocks, int k) {
        int bcount=0;
        for(int i=0;i<k;i++){
            char ch=blocks.charAt(i);
            if(ch == 'W'){
                bcount++;
            }
        }
        int minbcount=bcount;
        int start=1;
        int end=k;
        while(end < blocks.length()){
            if(blocks.charAt(end) == 'W'){
                bcount ++;
            }
            if(blocks.charAt(start-1) == 'W'){
                bcount--;
            }
            if(bcount < minbcount ){
                minbcount=bcount;
            }
            start++;
            end++;
        }
        return minbcount;
        
    }
}