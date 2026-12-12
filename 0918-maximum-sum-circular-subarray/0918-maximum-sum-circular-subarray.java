class Solution {
    public int maxSubarraySumCircular(int[] a) {
        int total=0;
        int maxsum=a[0];
        int minsum=a[0];
        int currmax=0;
        int currmin=0;
        for(int n:a)
        {
            currmax=Math.max(n,currmax+n);
            maxsum=Math.max(maxsum,currmax);
            currmin=Math.min(n,currmin+n);
            minsum=Math.min(minsum,currmin);
            total+=n;
        }
        if(maxsum<0)
        {
            return maxsum;
        }
        return Math.max(maxsum,total-minsum);
    }
}