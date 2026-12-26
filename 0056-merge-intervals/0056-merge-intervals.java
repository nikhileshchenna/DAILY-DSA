class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->a[0]-b[0]);
        int st = intervals[0][0];
        int end = intervals[0][1];
         
         Stack<int[]> stk = new Stack<>();
         stk.push(new int[]{st,end});
         for(int i=1;i<intervals.length;i++){
            int currst = intervals[i][0];
            int currend = intervals[i][1];

            if(!stk.isEmpty() && currst<=stk.peek()[1]){
                 st = Math.min(stk.peek()[0],currst);
                 end = Math.max(stk.peek()[1],currend);
                 stk.pop();
            }
            else{
                st = currst;
                end = currend;
            }
            stk.push(new int[]{st,end});
            
         }

        
        
          int arr[][] = new int[stk.size()][2];
          int k = stk.size()-1;
          while(!stk.isEmpty()){
            int temp[] = stk.pop();
             arr[k][0] =  temp[0];
             arr[k][1] = temp[1];
             k--;
          }
        return arr;
    }
}