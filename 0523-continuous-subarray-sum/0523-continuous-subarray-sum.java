class Solution {
    public boolean checkSubarraySum(int[] a, int k) {
        Map<Integer,Integer> map=new HashMap<>();
        map.put(0,-1);
        int prefixsum=0;
        for(int i=0;i<a.length;i++)
        {
            prefixsum+=a[i];
            int rem=prefixsum%k;
            if(map.containsKey(rem))
            {
                if(i-map.get(rem)>=2)
                {
                    return true;
                }
            }
                else
                {
                    map.put(rem,i);
                }
            
            
        }
        return false;
    }
}