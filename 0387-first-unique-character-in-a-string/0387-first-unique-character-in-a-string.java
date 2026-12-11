class Solution {
    public int firstUniqChar(String s) {/*
        int [] freq = new int [26];
        for(char c : s.toCharArray()){
            freq[c-'a']++;
        }
        for(int i = 0 ; i<s.length();i++){
            if(freq[s.charAt(i)-'a']==1){return i;}
        }
        return -1;


    */

    int count=0;
    boolean b =false;
    Map<Character,Integer> freq = new HashMap<>();
    for(int i = 0 ;i<s.length();i++){freq.put(s.charAt(i),freq.getOrDefault(s.charAt(i),0)+1);}
    for (int i = 0; i < s.length(); i++) {
            if (freq.get(s.charAt(i)) == 1) {
                return i;
            }
        }
        return -1;
}}