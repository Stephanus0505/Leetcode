class Solution {
    public String addStrings(String num1, String num2) {
        int a = num1.length()-1;

        int b = num2.length()-1;
        int c = 0;
        StringBuilder sb = new StringBuilder();

        while(a>=0||b>=0||c!=0){
        int d1 = (a>=0)? num1.charAt(a)-'0':0;
        int d2=(b>=0)?num2.charAt(b)-'0':0;
         
         int sum = d1+d2+c;
         c=sum/10;
         sb.append(sum%10);
        a--;
         b--;}return sb.reverse().toString();
        
    }
}