class Solution {
    public long subArrayRanges(int[] nums) {
        // // int max = Integer.MIN_VALUE;
        // // int min = Integer.MAX_VALUE;
        // long sum = 0;
        // for(int i=0;i<nums.length;i++){
        //    int max = Integer.MIN_VALUE;
        //    int min = Integer.MAX_VALUE;
        //     for(int j=i;j<nums.length;j++){
        //         max = Math.max(max,nums[j]);
        //         min = Math.min(min,nums[j]);
        //          sum += (max-min);
        //     }
           
        // }
        // return sum;
    //     int n = nums.length;
    //     int lse[] = new int[n];
    //     int nse[] = new int[n];
    //     Stack<Integer> st = new Stack<>();
        
    //     for(int i=0;i<n;i++){
    //         while(!st.isEmpty() && nums[i]<=nums[st.peek()]){
    //             st.pop();
    //         }
    //         lse[i] = st.isEmpty()?-1:st.peek();
    //         st.push(i);
    //     }
    //     st.clear();
    //     for(int i=n-1;i>=0;i--){
    //         while(!st.isEmpty() && nums[i]<nums[st.peek()]){
    //             st.pop();
    //         }
    //         nse[i] = st.isEmpty()?n:st.peek();
    //         st.push(i);
    //     }
    //     long sum1 = 0;
    //     for(int i=0;i<n;i++){
    //         int left = i-lse[i];
    //         int right = nse[i]-i;
    //         sum1 += (1L*left*right*nums[i]);
    //     }
    //    st.clear();
    //    int lge[] = new int[n];
    //    int nge[] = new int[n];
    //     for(int i=0;i<n;i++){
    //         while(!st.isEmpty() && nums[i]>=nums[st.peek()]){
    //             st.pop();
    //         }
    //         lge[i] = st.isEmpty()?-1:st.peek();
    //         st.push(i);
    //     }
    //     st.clear();
    //     for(int i=n-1;i>=0;i--){
    //         while(!st.isEmpty() && nums[i]>nums[st.peek()]){
    //             st.pop();
    //         }
    //         nge[i] = st.isEmpty()?n:st.peek();
    //         st.push(i);
    //     }
    //     long sum2 = 0;
    //     for(int i=0;i<n;i++){
           
    //         int left = i-lge[i];
    //         int right = nge[i]-i;
    //         sum2 += (1L*left*right*nums[i]);
    //     }

    //     return sum2-sum1;
    long ans = 0;
    int min = Integer.MAX_VALUE;
    int max = Integer.MIN_VALUE;
    for(int i=0;i<nums.length;i++){
       min = Integer.MAX_VALUE;
       max = Integer.MIN_VALUE;
        for(int j=i;j<nums.length;j++){
             min = Math.min(nums[j],min);
             max = Math.max(max,nums[j]);
             ans += (long)max-min;
        }
    }
    return ans;

    }
}