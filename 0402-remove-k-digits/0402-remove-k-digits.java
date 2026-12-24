class Solution {
    public String removeKdigits(String num, int k) {
        if(num.length()==k){
            return "0";
        }
        StringBuilder sb = new StringBuilder();

        Stack<Integer> st = new Stack<>();
        
        for(int i=0;i<num.length();i++){
            int temp = num.charAt(i)-48;
            while(!st.isEmpty() && k>0 && st.peek()>temp){
                st.pop();
                k--;
            }
            st.push(temp);
        }
        while(k>0){
            st.pop();
            k--;
        }
        while(!st.isEmpty()){
            sb.insert(0,st.pop());
        }
        int j = 0;
        boolean allzeros = true;
        for(int i=0;i<sb.length();i++){
            if(sb.charAt(i)!='0'){
                allzeros = false;
                break;
            }
        }
        if(allzeros){
            return "0";
        }

        int bp = 0;
        for(int i=0;i<sb.length();i++){
            if(sb.charAt(i)!='0'){
                bp = i;
                break;
            }
        }
        sb.delete(0,bp);
       
        return sb.toString();
    }
}