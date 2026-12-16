class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int count=0;
        int sum=0;
        for(int i=0;i<k;i++){

            sum += arr[i];
        }
        int avg1=sum/k;
        if(avg1 >= threshold){
            count++;
        }
        int start=1;
        int end=k;
        int avg2;
        
        while(end<arr.length){
            
            sum = sum+arr[end]-arr[start-1];
            avg2=sum/k;
            if(avg2 >= threshold){
                count++;
            }
            start++;
            end++;
            

        }
        return count;
        
    }
}