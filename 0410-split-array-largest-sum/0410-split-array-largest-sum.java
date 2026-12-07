class Solution {
    public int splitArray(int[] a, int k) {
        int low=0;
        int high=0;
        for(int num:a)
        {
            low=Math.max(low,num);
            high=high+num;
        }
        int ans=high;
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(cansplit(a,k,mid))
            {
                ans=mid;
                high=mid-1;
            }
            else
            {
                low=mid+1;
            }
        }
        return ans;
    }
    private boolean cansplit(int a[],int k,int maxsum)
    {
        int count=1;
        int currsum=0;
        for(int num:a)
        {
            if(currsum+num<=maxsum)
            {
                currsum+=num;
            }
            else
            {
                count++;
                currsum=num;
            }
        }
        return count<=k;
    }
}