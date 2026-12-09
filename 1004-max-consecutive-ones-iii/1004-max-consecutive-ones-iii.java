class Solution {
    public int longestOnes(int[] a, int k) {
        
        int left=0;
        int zerocount=0;
        int n=a.length;
        for(int right=0;right<n;right++)
        {
            if(a[right]== 0)
            {
                zerocount++;
            }
            if(zerocount>k)
            {
                if(a[left]==0)
                {
                zerocount--;
                }
                left++;
            }
            
        }
        return n-left;
    }
}