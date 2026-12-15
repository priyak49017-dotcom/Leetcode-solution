class Solution {
    public int maxFrequencyElements(int[] nums) {
        int[]freq=new int[101];
        int max=0;
        for(int i=0;i<nums.length;i++){
            int val=nums[i];
            freq[val]++;
            if(freq[val] >= max){
                max=freq[val];
            }
        }
            int sum=0;
            for(int i=0;i<101;i++){
                if(freq[i] == max){
                    sum += freq[i];
                }
            }
            return sum;

        
        
    }
}