class Solution {
    public int findCenter(int[][] edges) {
        int l = edges[0][0];
        int r = edges[0][1];
        for(int i=1;i<edges.length;i++){
            if(edges[i][0]==l || edges[i][1]==l){
                return l;
            }
            else if(edges[i][0]== r || edges[i][1]==r){
                return r;
            }
        }
        return -1;
    }
}