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

        // TreeSet<Integer>ans=new TreeSet<>();
        // for(int i:bulbs){
        //     if(ans.contains(i)){
        //         ans.remove(i);
        //     }
        //     else{
        //         ans.add(i);
        //     }

        // }
        // return new ArrayList<>(ans);

        //HASHMAP

        Map<Integer,Integer>ans=new HashMap<>();
        for(int i:bulbs){
            ans.put(i,ans.getOrDefault(i,0)+1);
        }
        List<Integer>res=new ArrayList<>();
        for(Map.Entry<Integer,Integer> i:ans.entrySet()){
            if(i.getValue()%2==1){
                res.add(i.getKey());
            }
        }
        Collections.sort(res);
        return res;


    }
}