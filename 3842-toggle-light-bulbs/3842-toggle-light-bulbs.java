class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] ans=new boolean[101];
        for(int i:bulbs){
            ans[i]=!ans[i];
        }
        List<Integer>res=new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(ans[i]){
                res.add(i);
            }
        }
        return res;
    }
}