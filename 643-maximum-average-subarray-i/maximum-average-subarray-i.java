class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum=0;
        for(int i=0;i<k;i++){
            sum+=nums[i];

        }
        double maxsum=sum;
        int start=1;
        int end=k;
        while(end < nums.length){
            sum = sum+nums[end]-nums[start-1];
            if(sum > maxsum){
                maxsum=sum;
            }
            start++;
            end++;

        }
        return maxsum/k;
        
    }
}