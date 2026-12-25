class Solution {
    public boolean isNStraightHand(int[] hand, int gs) {
        if(hand.length%gs!=0){
            return false;
        }
       TreeMap<Integer,Integer> mp = new TreeMap<>();
       for(int i=0;i<hand.length;i++){
         mp.put(hand[i],mp.getOrDefault(hand[i],0)+1);
       }
      
     
     while(!mp.isEmpty()){
        int min = mp.firstKey();
         for(int j=min;j<min+gs;j++){
            if(!mp.containsKey(j)){
                return false;
            }
            else{
                mp.put(j,mp.get(j)-1);
            }
            if(mp.get(j)==0){
                mp.remove(j);
            }

         }
     }
     return true;
    }
}