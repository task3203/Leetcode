class Solution {
    public String longestPalindrome(String s) {
        
        //ashfdfhlo -> hfdfh
        //012345678 -> 23456
        ///5
        //len=5
        //end-start=0-0<5
        //bab-> h start, h end
        //5/2=2.5  hf d hf 
        int start = 0;
        int end = 0 ;
        for(int i=0; i<=s.length(); i++){
            int len1 = expandFromCentre(s, i, i+1);
            int len2 = expandFromCentre(s, i, i);
            int length = Math.max(len1, len2);
            if(end-start<length){
                start= i-(length-1)/2;
                //    =0-(5-1)/2=-2 = h
                end = i+length/2;
                //   =0+5/2= 2 = h
                
            }
        }
        
            return s.substring(start, end+1);
                
        }
    

    
    int expandFromCentre( String s, int i, int j){
        while(i>=0 && j<s.length() && s.charAt(i) == s.charAt(j)){
            i--;
            j++;
        }
        return j-i-1;
        }
    
}