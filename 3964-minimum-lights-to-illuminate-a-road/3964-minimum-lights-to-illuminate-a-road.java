class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int diff[] = new int[n];
        for(int i=0;i<n;i++){
            if(lights[i]!=0){
                int st = Math.max(0,i-lights[i]);
                int end = Math.min(n-1,i+lights[i]);
                diff[st] += lights[i];
                if(end+1<n){
                diff[end+1] -= lights[i];
                }
            }
        }
        int prefix = 0;
        for(int i=0;i<n;i++){
            prefix += diff[i];
            diff[i] = prefix;
        }
        int count = 0;
        int i =0;
        int max = Integer.MIN_VALUE;
        while(i<n-1){
            

            if(diff[i]==0 && diff[i+1]==0){
                
                    i = i+1;
                    int l = Math.max(0,i-1);
                    int r = Math.min(n-1,i+1);
                    count++;

                    
                    i = r+1;
                 
            }
            else if(diff[i]==0 && diff[i+1]!=0){
                count++;
                 int l = Math.max(0,i-1);
                 int r = Math.min(n-1,i+1);
                i = r+1;
            }
            else{
                i++;
            }
           
        }
        if(i==n-1 && diff[n-1]==0){
            return count+1;
        }
        return count;
    }
}