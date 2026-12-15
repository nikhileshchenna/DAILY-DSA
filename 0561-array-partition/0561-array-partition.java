class Solution {
    public int arrayPairSum(int[] nums) {
        Arrays.sort(nums);
        int l = 0;
        int r = l+1;
        int sum = 0;
        for(int i=0;i<nums.length-1;i+=2){
            l = i;
            r = l+1;
            sum += Math.min(nums[l],nums[r]);
        }
        return sum;
    }
}