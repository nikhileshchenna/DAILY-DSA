class Solution {
    public int findContentChildren(int[] g, int[] s) {
        // HashMap<Integer,Integer> mp = new HashMap<>();
        // for(int i=0;i<s.length;i++){
        //     mp.put(s[i],mp.getOrDefault(s[i],0)+1);
        // }
        // int count = 0;
        // for(int i =0 ;i<g.length;i++){
        //     if(mp.containsKey(g[i])){
        //         count++;
        //         mp.put(g[i],mp.get(g[i])-1);
        //         if(mp.get(g[i])==0){
        //             mp.remove(g[i]);
        //         }
        //     }
        // }
        // return count;
        Arrays.sort(g);
        Arrays.sort(s);
        int count =0 ;
        int i =0;
        int j = 0;
        while(i<g.length && j<s.length){
            if(g[i]<=s[j]){
                count++;
                i++;
                j++;
            }
            else if(g[i]>s[j]){
                j++;
            }
            else{
                i++;
            }

        }
        return count;
    }
}