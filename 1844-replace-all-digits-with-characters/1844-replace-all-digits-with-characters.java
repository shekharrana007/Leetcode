class Solution {
    public String replaceDigits(String s) {
        String res="";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                char y=s.charAt(i-1);
                char x=(char)(y+(ch-'0'));
                res=res+x;
            }
            else{
                res=res+ch;
            }

        }
        return res;
    }
}