class Solution {
    public int minElement(int[] nums) {
        int arr[]=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            int sum=0;
            int n=nums[i];
            while(n > 0){
                int dig=n%10;
                sum += dig;
                n=n/10;
            }
            arr[i]=sum;

        }
        int min=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i] < min){
                min=arr[i];
            }

        }
        return min;
        
    }
}