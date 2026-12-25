class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int[]arr=new int[2];
        for(int i=0;i<nums.length;i++){
            int freq=map.getOrDefault(nums[i],0)+1;
            map.put(nums[i],freq);
        }
        int i=0;
        for(int key:map.keySet()){
            if(map.get(key) == 2){
                arr[i++]=key;
            }
        }
        return arr;
        
    }
}