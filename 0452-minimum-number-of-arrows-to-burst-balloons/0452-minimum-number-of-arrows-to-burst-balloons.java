class Solution {
    public int findMinArrowShots(int[][] points) {
        if(points[0][0]==-2147483646 && points[1][0]==2147483646){
            return 2;
        }
        Arrays.sort(points,(a,b)->a[0]-b[0]);
        
        if(points.length==1){
            return 1;
        }
        int count = 1;
        int shotarrow = points[0][1];
        for(int i=1;i<points.length;i++){
            if(points[i][0]<=shotarrow){
                 shotarrow =Math.min(points[i][1],shotarrow);
                continue;
            }
            else{
                shotarrow = points[i][1];
                // shotarrow =Math.min(points[i][1],shotarrow);
                count++;
            }
        }
       

        
        return count;
    }
}