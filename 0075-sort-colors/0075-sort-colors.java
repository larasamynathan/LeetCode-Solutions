class Solution {
    public int[] sortColors(int[] a) {
    int n=a.length;
    int low=0,mid=0,high=n-1;
    while(mid<=high)
    {
        if(a[mid]==0)
        {
            a[mid]=a[low];
            a[low]=0;
            low++;
            mid++;
        }
        else if(a[mid]==1)
        {
            mid++;
        }
        else
        {
            a[mid]=a[high];
            a[high]=2;
            high--;
        }
    }
    return a;
    }
}