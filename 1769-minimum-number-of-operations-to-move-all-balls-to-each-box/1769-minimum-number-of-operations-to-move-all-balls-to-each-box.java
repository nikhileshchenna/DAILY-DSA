class Solution {
    public int[] minOperations(String boxes) {
        char ch[]  = boxes.toCharArray();
        int n = ch.length;
        int Ocount = 0;
        int ltor[] = new int[n];
        int rtol[] = new int[n];
        for(int i=0;i<n;i++){
            
            if(i==0 && ch[i]=='0'){
                ltor[i] = 0;
            }
            else if(i==0 && ch[i]=='1'){
                Ocount++;
                ltor[i]=0;
            }
            else{
                ltor[i] = ltor[i-1]+Ocount;
                if(ch[i]=='1'){
                    Ocount++;
                }
            }

        }
        Ocount = 0;
         for(int i=n-1;i>=0;i--){
            
            if(i==n-1 && ch[i]=='0'){
                rtol[i] = 0;
            }
            else if(i==n-1 && ch[i]=='1'){
                Ocount++;
                rtol[i]=0;
            }
            else{
                rtol[i] = rtol[i+1]+Ocount;
                if(ch[i]=='1'){
                    Ocount++;
                }
            }

        }
        for(int i=0;i<n;i++){
            ltor[i] = ltor[i]+rtol[i];
        }
        return ltor;
    }
}