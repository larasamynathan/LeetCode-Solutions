class Solution {
    public int numSubarrayProductLessThanK(int[] a, int k) {
        if(k<=1) return 0;
        int left=0;
        int product=1;
        int count=0;
        for(int right=0;right<a.length;right++)
        {
            product*=a[right];
            while(product>=k)
            {
                product/=a[left];
                left++; 
            }
            count+=right-left+1;
        }
       return count;
    }
}