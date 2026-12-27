class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        Deque<int[]> dq = new ArrayDeque<>();
        ArrayList<ArrayList<Integer>> ll  = new ArrayList<>();

        for(int i=0;i<intervals.length;i++){
           ll.add(new ArrayList(Arrays.asList(intervals[i][0],intervals[i][1])));
        }
    int l = 0, r = ll.size() - 1;

    while(l <= r) {
    int mid = l + (r-l)/2;

    if(ll.get(mid).get(0) >= newInterval[0]) {
        r = mid-1;
    } else {
        l = mid + 1;
    }
        }
    ll.add(l,new ArrayList(Arrays.asList(newInterval[0],newInterval[1])));

    int arr[][] = new int[ll.size()][2];

    for(int i=0;i<ll.size();i++){
        
        arr[i][0] = ll.get(i).get(0);
        arr[i][1] = ll.get(i).get(1); 
    }

        int st = arr[0][0];
        int end = arr[0][1];
        
        dq.offerLast(new int[]{st,end});
        for(int i=1;i<arr.length;i++){
            int currst = arr[i][0];
             int currend = arr[i][1];
            if(currst<=end){
                int temp[] = dq.pollLast();
                st = Math.min(temp[0],currst);
                end = Math.max(temp[1],currend);
                
            }
            else{
                st = currst;
                end = currend;
            }
            dq.offerLast(new int[]{st,end});;
        }

       int last[][] = new int[dq.size()][2];
       int i = 0;
       while(!dq.isEmpty()){
         
           last[i++] = dq.pollFirst();

       }

        
        return last;
    }
}