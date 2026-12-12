class Solution {
    public boolean isAnagram(String s, String t) {
    /*HashMap<Character,Integer> map = new HashMap<>();

    if(s.length()!=t.length()){
        return false;
    }
    int i =0;
    while( i <s.length()){
      map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
      i++;
      }
    for(char j :t.toCharArray()){
        if(map.containsKey(j)){
            if(map.get(j)<=0){
                return false;
            }
            else{map.put(j,map.get(j)-1);
            }
            
                
        }
        else{
           return false;
        }
    }

    return true;*/

    int [] freq = new int[26];

    if(s.length()!=t.length()){return false;}

    int i = 0;
    while(i<s.length())
    {
        freq[s.charAt(i)-'a']++;
        freq[t.charAt(i)-'a']--;
        i++;
    }

    for(int c : freq){
        if(c!=0){
            return false;
        }
    }
    return true;

}
    
}