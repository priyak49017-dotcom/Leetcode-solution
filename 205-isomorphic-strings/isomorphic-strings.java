class Solution {
    public boolean isIsomorphic(String s, String t) {
        char t1[]=t.toCharArray();
        if(s.length()!=t1.length){
            return false;
        }
        HashMap<Character,Character>map=new HashMap<>();
        HashSet<Character>set=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char sch=s.charAt(i);
            char tch=t1[i];
            if(map.containsKey(sch)){
                if(map.get(sch) != tch){
                    return false;
                }
                }else{
                    if(set.contains(tch)){
                        return false;
                    }
                
            
            map.put(sch,tch);
            set.add(tch);
        }
        }
        return true;

        
    }
}