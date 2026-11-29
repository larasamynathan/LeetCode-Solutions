class Solution {
    public long maximumSubarraySum(int[] a, int k) {
      int [] freq=new int[100001];
      int left=0;
      int count=0;
      long sum=0;
      long maxsum=0;
      for(int right=0;right<a.length;right++)
      {
        int num=a[right];
        sum=sum+num;
        freq[num]++;
        if(freq[num]==1)
        {
            count++;
        }
        if(right-left+1>k)
        {
            int removed=a[left];
            sum=sum-removed;
            freq[removed]--;
            if(freq[removed]==0)
            {
                count--;
            }
            left++;
        }
        if(right-left+1==k && count==k)
        {
            maxsum=Math.max(maxsum,sum);
        }
      }

     return maxsum;
    }
}