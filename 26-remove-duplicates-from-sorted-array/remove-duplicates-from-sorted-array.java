class Solution {
    public int removeDuplicates(int[] nums) {
        HashSet<Integer>set=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        int k=0;
        for(int s:set){
            nums[k++]=s;
        }
        Arrays.sort(nums,0,k);
        return k;
        
    }
}