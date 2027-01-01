class Solution {
    public int lengthOfLastWord(String s) {
        String clean = s.trim().replaceAll("\\s+"," ");
        int pointer = 0;
        for(int i =0;i<clean.length();i++){
            if(clean.charAt(i)==' '){
                pointer = i+1;
            }
            else if (i==clean.length()-1){
                return clean.length()-pointer;
            }

        }
        return clean.length()-pointer+1;
        
    }
}