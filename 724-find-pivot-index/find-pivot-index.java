class Solution {
    public int pivotIndex(int[] nums) {
        int pf[]=new int[nums.length];
        int sf[]=new int[nums.length];
        pf[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            pf[i]=pf[i-1]+nums[i];
        }
        sf[nums.length-1]=nums[nums.length-1];
        for(int i=nums.length-2;i>=0;i--){
            sf[i]=sf[i+1]+nums[i];
        }
        for(int j=0;j<nums.length;j++){
            int leftsum=0;
            int rightsum=0;
            if(j==0){
                leftsum=0;
            }else{
                leftsum =pf[j-1];
            }
            if(j == nums.length-1){
                rightsum=0;
            }else{
                rightsum=sf[j+1];
            }
            if(leftsum == rightsum){
                return j;
            }

        }
        return -1;
        
    }
}