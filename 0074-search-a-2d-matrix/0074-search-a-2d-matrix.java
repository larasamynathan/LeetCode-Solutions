class Solution {
    public boolean searchMatrix(int[][] a, int target) {
        int m=a.length;
        int n=a[0].length;
        int top=0;
        int bottom=m-1;
        int row=-1;
        while(top<=bottom)
        {
            int mid=(top+bottom)/2;
            if(target>=a[mid][0] && target <=a[mid][n-1])
            {
                row=mid;
                break;
            }
            else if(target<a[mid][0])
            {
                bottom=mid-1;
            }
            else
            {
                top=mid+1;
            }
        }
        if(row==-1) return false;
        int left=0; 
        int right=n-1;
        while(left<=right)
        {
            int mid=(left+right)/2;
            if(a[row][mid]==target)
            {
                return true;
            }
            else if(a[row][mid]<target)
            {
                left=mid+1;
            }
            else
            {
                right=mid-1;
            }
        }
        
    return false;
        
    }
}