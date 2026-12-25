class KthLargest {
    ArrayList<Integer> ll = new ArrayList<>();
    int sz = 0;
    public KthLargest(int k, int[] nums) {
        sz = k;
        Arrays.sort(nums);
        for(int i : nums){
            ll.add(i);
        }
    }
    
    public int add(int val) {
         int l = 0;
         int r = ll.size();
        
         while(l<r){
            int mid = l+(r-l)/2;
            if(ll.get(mid)==val){
                ll.add(mid,val);
                return ll.get(ll.size()-sz);
            }
           else if(val<ll.get(mid)){
                r = mid;
            }
            else{
                l = mid+1;
            }
         }
         ll.add(l,val);
         return ll.get(ll.size()-sz);
         


    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */