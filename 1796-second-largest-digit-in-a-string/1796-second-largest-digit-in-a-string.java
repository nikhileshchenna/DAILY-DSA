class Solution {
    public int secondHighest(String s) {
      
      int fstlg = Integer.MIN_VALUE;
      int sndlg = Integer.MIN_VALUE;
      
      for(int i=0;i<s.length();i++){
        char ch = s.charAt(i);
        if(ch>=48 && ch<=57){
            int curr = ch-'0';
            if(curr>sndlg && curr>fstlg){
                sndlg = fstlg;
                fstlg = curr;
            }
            else if(curr>sndlg && curr<fstlg){
                sndlg = curr;
            }
        }
      }
       return sndlg == Integer.MIN_VALUE ? -1 : sndlg;

    }
}