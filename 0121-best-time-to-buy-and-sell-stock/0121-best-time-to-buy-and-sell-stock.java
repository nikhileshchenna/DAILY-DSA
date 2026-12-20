class Solution {
    public int maxProfit(int[] prices) {
      

        int profit = 0;
        int min = Integer.MAX_VALUE;
       for(int i=0;i<prices.length;i++){
            if(prices[i]<min){
                min = prices[i];
            }
            else{
                if(prices[i]-min>=profit){
                    profit = prices[i]-min;
                }
            }
       }
       return profit;
        // int min = prices[0];
        // int profit = 0;
        // int arr[] = new int[prices.length];
        // for(int i=0;i<arr.length;i++){
        //     min = Math.min(min,prices[i]);
        //     arr[i] = Math.min(prices[i],min);
        // }
        // for(int i=arr.length-1;i>=0;i--){
        //     profit = Math.max(prices[i]-arr[i],profit);
        // }
        // return profit;
    }
}