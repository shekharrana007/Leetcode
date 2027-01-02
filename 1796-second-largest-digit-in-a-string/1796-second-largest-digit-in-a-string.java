class Solution {
    public int secondHighest(String s) {
        int m=-1;
        int mi=-1;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int num=ch-'0';
                if(num>m){
                mi=m;
                m=num;   
            }
            else if(num<m && num>mi){
                mi=num;
            }
            }
        }
        return mi;
    }
}