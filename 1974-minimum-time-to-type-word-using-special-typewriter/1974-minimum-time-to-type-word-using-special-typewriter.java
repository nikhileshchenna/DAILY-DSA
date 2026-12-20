class Solution {
    public int minTimeToType(String word) {
        int count = 0;
        for(int i=0;i<word.length();i++){
            char ch = word.charAt(i);
            if(i==0){
               int ans =  Math.abs(word.charAt(i)-'a');
               count += Math.min(ans,Math.abs(26-ans));
                count++;
            }
            else{
               int ans =  Math.abs(word.charAt(i-1)-ch);
               count += Math.min(ans,Math.abs(26-ans));
               count++;
            }
        }
        return count;
    }
}