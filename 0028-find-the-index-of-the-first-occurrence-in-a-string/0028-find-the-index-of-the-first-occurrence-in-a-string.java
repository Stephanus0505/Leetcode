class Solution {
    public int strStr(String haystack, String needle) {
      
       int first = 0;
       int second = 0;

       while(first<haystack.length()){
        if(haystack.charAt(first)==needle.charAt(second)){
            if(second==needle.length()-1){return first-second;}
            
            first++;
            second++;
        }
        else{
        first=first-second+1;
        second = 0 ;
        
        }
        
       }
       return -1;
    }
}