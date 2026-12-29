class KthLargest {
    ArrayList<Integer> ll = new ArrayList<>();
    int t = 0;
    public KthLargest(int k, int[] nums) {
        t = k;
        Arrays.sort(nums);
        for(int i : nums){
            ll.add(i);
        }
    }
    
    public int add(int val) {
        int l = 0;
        int r = ll.size()-1;
        while(l<=r){
            int mid = l+(r-l)/2;
            if(val<=ll.get(mid)){
                r = mid-1;
            }
            else{
                l = mid+1;
            }
        }
        ll.add(l,val);

        return ll.get(ll.size()-t);
    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */