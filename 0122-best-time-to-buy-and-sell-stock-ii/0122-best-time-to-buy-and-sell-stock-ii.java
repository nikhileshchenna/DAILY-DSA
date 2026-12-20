class Solution {
    public int maxProfit(int[] prices) {

        int n = prices.length;
       
        int profit =0;
        for(int i=0;i<n-1;i++){
            int val = prices[i+1]-prices[i];
            if(val>=0){
                profit += val;
            }
        }
        return profit;
    }
}