class Solution {
    public String removeKdigits(String num, int k) {
        if(num.length()==k){
            return "0";
        }
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<num.length();i++){
            int n = num.charAt(i)-'0';
            while(!st.isEmpty() && n<st.peek() && k>0){
                k--;
                st.pop();
            }
                st.push(n);
        }
        while(k > 0) {
             st.pop();
              k--;
         }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            
           char ch = (char)(st.pop()+'0');
           sb.insert(0,ch); 
           
        }
        for(int i=0;i<sb.length();i++){
            if(sb.charAt(i)!='0'){
                sb = sb.delete(0,i);
                break;
            }
        }
        boolean isallzero = true;
        for(int i=0;i<sb.length();i++){
            if(sb.charAt(i)!='0'){
                isallzero = false;
                break;
            }
        }
        if(isallzero){
            return "0";
        }
        return sb.toString();
    }
}