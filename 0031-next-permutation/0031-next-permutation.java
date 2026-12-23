class Solution {
    public void nextPermutation(int[] nums) {
        
        int n = nums.length;
        if(n<=1){
            return;
        }
        int bp = -1;
        for(int i=n-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                bp = i;
                break;
            }
        }    
        if(bp==-1){
            Arrays.sort(nums);
            return;
        } 
        int bp2= 0;
        boolean isg = false;
        for(int i=n-1;i>bp;i--){
            if(nums[i]>nums[bp]){
                //swap
                bp2 = i;
                isg = true;
                break;
            }
        }
        if(isg){
        int temp = nums[bp];
        nums[bp] = nums[bp2];
        nums[bp2] = temp;
        }
        int j = bp+1;
        int k = n-1;
        while(j<k){
             int temp = nums[j];
             nums[j] = nums[k];
             nums[k] = temp;
             j++;
             k--;
        }

return ;

    }
}