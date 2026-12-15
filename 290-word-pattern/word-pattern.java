class Solution {
    public boolean wordPattern(String pattern, String s) {
        String word[]=s.split(" ");
        if(pattern.length() != word.length){
            return false;
        }
        HashMap<Character,String>map=new HashMap<>();
        HashSet<String>set=new HashSet<>();
        for(int i=0;i<pattern.length();i++){
            char ch=pattern.charAt(i);
            String words=word[i];
            if(map.containsKey(ch)){
                if(!map.get(ch).equals(words)){
                    return false;
                }
            }else{
                    if(set.contains(words)){
                        return false;
                    }
                    map.put(ch,words);
                    set.add(words);

                }

            
            
        }
        return true;
        
        
    }
}