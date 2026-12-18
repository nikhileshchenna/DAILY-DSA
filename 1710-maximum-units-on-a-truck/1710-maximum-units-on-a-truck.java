class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes,(a,b)->Integer.compare(b[1],a[1]));
        int sum = 0;
        for(int[] boxes : boxTypes){
           
            // if(boxes[0]>truckSize && truckSize>0){
            //     sum += truckSize*boxes[1];
            //     truckSize = 0;
                
            // }
            // else{
            //     sum += boxes[0]*boxes[1];
            //     truckSize -= boxes[0];
            // }
             int take = Math.min(boxes[0], truckSize);

            sum += take * boxes[1];
            truckSize -= take;

            if(truckSize==0){
                break;
            }
        }
        return sum;
    }
}