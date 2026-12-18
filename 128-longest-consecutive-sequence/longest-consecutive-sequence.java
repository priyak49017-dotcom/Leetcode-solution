class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0){
            return 0;
        }
        HashSet<Integer>set=new HashSet<>();
        for(int n:nums){
            set.add(n);
        }
        int count=0;
        int max=0;
        for(int n1:set){
            if(!set.contains(n1-1)){
                count=1;
                int n2=n1;
            
            while(set.contains(n2+1)){
                count++;
                n2++;
            }
            max=Math.max(max,count);

        }
        }
        return max;
        
        
    }
}