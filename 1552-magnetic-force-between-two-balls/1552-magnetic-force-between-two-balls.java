import java.util.Arrays;
class Solution {
    public int maxDistance(int[] a, int m) {
        Arrays.sort(a);
        int low=1;
        int high=a[a.length-1]-a[0];
        int ans=0;
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(canplace(a,m,mid))
            {
                ans=mid;
                low=mid+1;
            }
            else
            {
                high=mid-1;
            }
        }
        
        return ans;
    }
    private boolean canplace(int a[],int m,int dist)
    {
        int count=1;
        int last=a[0];
        for(int i=1;i<a.length;i++)
        {
            if(a[i]-last>=dist)
            {
                count=count+1;
                last=a[i];
            }
            if(count>=m) return true;
        }
        
    return false;
    }
}