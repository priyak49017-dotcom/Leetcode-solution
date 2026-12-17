class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int strt=0;
        int end=0;
        int minlen=nums.length+1;
        int sum=0;
        while(end < nums.length){
            sum += nums[end];
            while ( sum >= target){
                sum = sum-nums[strt];
                if((end-strt+1)<minlen){
                    minlen=end-strt+1;

                }
                
                strt++;
            }
            end++;

        }
        return minlen==nums.length+1?0:minlen;
        
        
        
    }
}