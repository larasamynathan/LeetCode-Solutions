class Solution {
    public int kthSmallest(int[][] a, int k) {
        int n=a.length;
        int low=a[0][0];
        int high=a[n-1][n-1];
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            int count=countLessEqual(a,n,mid);
            if(count<k)
            {
                low=mid+1;
            }
            else
            {
                high=mid-1;
            }
        }
        return low;
        
    }
    private int countLessEqual(int[][] a,int n,int target)
    {
        int row=n-1;
        int col=0;
        int count=0;
        while(row>=0 && col<n)
        {
            if(a[row][col]<=target)
            {
                count+=(row+1);
                col++;
            }
            else
            {
                row--;
            }
        }
    return count;
    }
}