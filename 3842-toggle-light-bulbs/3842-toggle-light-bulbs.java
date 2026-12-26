class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        //BOOLEAN METHOD
        // boolean[] ans=new boolean[101];
        // for(int i:bulbs){
        //     ans[i]=!ans[i];
        // }
        // List<Integer>res=new ArrayList<>();
        // for(int i=1;i<=100;i++){
        //     if(ans[i]){
        //         res.add(i);
        //     }
        // }
        // return res;

        //HASHSET METHOD
        // Set<Integer>ans=new HashSet<>();
        // for(int i:bulbs){
        //     if(ans.contains(i)){
        //         ans.remove(i);
        //     }else{
        //         ans.add(i);
        //     }
        // }
        // List<Integer>res=new ArrayList<>(ans);
        // Collections.sort(res);
        // return res;


        //TREESET

        TreeSet<Integer>ans=new TreeSet<>();
        for(int i:bulbs){
            if(ans.contains(i)){
                ans.remove(i);
            }
            else{
                ans.add(i);
            }

        }
        return new ArrayList<>(ans);


    }
}