class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
       return atmk(nums,k)-atmk(nums,k-1);
    }
    public static int atmk(int nums[],int k){
            int oc = 0;
            int subs = 0;
            int j = 0;
            for(int i=0;i<nums.length;i++){
                if(nums[i]%2!=0){
                    oc++;
                }
                while(j<=i && oc>k){

                    if(nums[j]%2!=0){
                        oc--;
                    }
                    j++;
                }
               
                subs+=(i-j+1);
                
            }
            return subs;
    }
}