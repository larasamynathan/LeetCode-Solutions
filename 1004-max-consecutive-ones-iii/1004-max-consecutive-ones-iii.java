class Solution {
    public int longestOnes(int[] a, int k) {
        int zerocount=0;
        int start=0;
        int max_ones=0;
        for(int end=0;end<a.length;end++)
        {
            if(a[end]==0)
            {
                zerocount++;
            }
            while(zerocount>k)
            {
                if(a[start]==0)
                zerocount--;
                start++;
            }
            max_ones=Math.max(max_ones,end-start+1);
        }
        return max_ones;
    }
}