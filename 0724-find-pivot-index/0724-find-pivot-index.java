class Solution {
    public int pivotIndex(int[] a) {
        int totalsum=0;
        for(int n:a)
        {
            totalsum+=n;
        }
        int leftsum=0;
        for(int i=0;i<a.length;i++)
        {
            int rightsum=totalsum-leftsum-a[i];
            if(leftsum==rightsum)
            {
                return i;
            }
            leftsum+=a[i];
        }
        return -1;
        }
    }