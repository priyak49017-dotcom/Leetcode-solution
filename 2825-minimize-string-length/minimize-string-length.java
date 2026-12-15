class Solution {
    public int minimizedStringLength(String s) {
        int freq[]=new int[26];
        for(int i=0;i<s.length();i++){
            char s1=s.charAt(i);
            freq[s1-'a']++;

        }
        int count=0;
        for(int i=0;i<26;i++){
            if(freq[i] >= 1){
                count++;
            }
        }
        return count;
        
    }
}