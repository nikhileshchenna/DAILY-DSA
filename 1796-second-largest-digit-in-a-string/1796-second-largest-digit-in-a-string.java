class Solution {
    public int secondHighest(String s) {
        char ch[] = s.toCharArray();
        int max = Integer.MIN_VALUE;
        int sec_max = Integer.MIN_VALUE;
        for(int i=0;i<ch.length;i++){
            boolean isdigit = (ch[i]>=48 && ch[i]<=57);
            if(isdigit){
                int num = ch[i]-'0'; 
                if(num>max){
                   sec_max = max;
                   max = num;
                   
                }
                else{
                    if(num>sec_max && num<max){
                        sec_max = num;
                    }
                }
            }
        }
        return sec_max == Integer.MIN_VALUE ? -1 : sec_max;
    }
}