class Solution {
    public int maxAbsoluteSum(int[] a) {
        int currmax=0;
        int currmin=0;
        int maxsum=0;
        int minsum=0;
        for(int n:a)
        {
            currmax=Math.max(n,currmax+n);
            maxsum=Math.max(maxsum,currmax);
            currmin=Math.min(n,currmin+n);
            minsum=Math.min(minsum,currmin);
        }
        return Math.max(maxsum,Math.abs(minsum));
    }
}