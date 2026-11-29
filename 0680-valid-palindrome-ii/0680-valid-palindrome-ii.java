public class Solution {
    public static boolean validPalindrome(String s) {
        int start=0;
        int end=s.length()-1;
        while(start<end)
        {
            if(s.charAt(start)!=s.charAt(end))
            {
                return ispalindrome(s,start+1,end) || ispalindrome(s,start,end-1);
            }
            start++;
            end--;
        }
      return true;
    }
    public static boolean ispalindrome(String s,int l,int r){
        int start=l;
        int end=r;
        while(start<end)
        {
            if(s.charAt(start)!=s.charAt(end))
            {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}
    