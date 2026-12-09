class Solution {
    public void moveZeroes(int[] a) {
        int n=a.length;
        int left=0;
        for(int right=0;right<n;right++)
        {
            if(a[right]!=0)
            {
                int temp=a[right];
                a[right]=a[left];
                a[left]=temp;
                left++;
            }
        }
    }
}