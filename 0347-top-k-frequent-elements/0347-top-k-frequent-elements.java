class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> mp = new HashMap<>();
        HashSet<Integer> hs = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
            hs.add(nums[i]);
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> (b[1]-a[1]));

        for(int i=0;i<nums.length;i++){
            if(mp.containsKey(nums[i])){
                pq.offer(new int[]{nums[i],mp.get(nums[i])});
                mp.remove(nums[i]);
            }
        }
        int arr[] = new int[k];
        int i = 0;
        while(i<k){
            arr[i++] = pq.poll()[0];
        }

return arr;
    }
}