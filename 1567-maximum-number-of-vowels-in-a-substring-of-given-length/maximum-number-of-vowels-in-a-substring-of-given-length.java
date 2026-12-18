class Solution {
    public int maxVowels(String s, int k) {
        int count=0;
        for(int i=0;i<k;i++){
            char ch=s.charAt(i);
            if(ch == 'a' ||ch == 'e' ||ch == 'i' ||ch == 'o' ||ch == 'u'){
                count++;
            }
            
        }
        int maxcount=count;
        int start=1;
        int end=k;
        while(end<s.length()){
            if(isVowel(s.charAt(end))){
                count++;
            }
            if(isVowel(s.charAt(start-1))){
      
                count--;
            }
            if(count > maxcount){
                maxcount=count;
            }
            start++;
            end++;
        }
        return maxcount;

        
    }
    public static boolean isVowel(char ch){
        return ch == 'a' ||ch == 'e' ||ch == 'i' ||ch == 'o' ||ch == 'u';
    }
}