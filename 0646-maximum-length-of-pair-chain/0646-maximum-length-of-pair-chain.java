class Solution {
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs,(a,b)->Integer.compare(a[1],b[1]));
        int curmax = Integer.MIN_VALUE;
        int count = 0;
        for(int[] pair : pairs){
            if(curmax<pair[0]){
                count++;
                curmax = pair[1];
            }
        }
        return count;
    }
}