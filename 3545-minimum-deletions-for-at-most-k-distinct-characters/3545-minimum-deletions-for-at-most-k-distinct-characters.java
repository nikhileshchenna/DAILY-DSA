class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> mp = new HashMap<>();
        for(int i=0;i<s.length();i++){
            mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0)+1);
        }
        if(mp.size()<=k){
            return 0;
        }
        int delcount = mp.size()-k;
        int freq[] = new int[mp.size()];
        int i = 0;
        for(int oneset  : mp.values()){
            freq[i++] = oneset;
            
        }
        Arrays.sort(freq);
        int count =0;
        for(int j=0;j<delcount;j++){
            count += freq[j];
        }
        return count;
    }
}