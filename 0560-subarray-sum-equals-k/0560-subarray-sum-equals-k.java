class Solution {
    public int subarraySum(int[] a, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        int count=0;
        int prefixsum=0;
        for(int n:a)
        {
            prefixsum+=n;
            if(map.containsKey(prefixsum-k))
            {
                count+=map.get(prefixsum-k);
            }
            map.put(prefixsum,map.getOrDefault(prefixsum,0)+1);
        }
        
        return count; 
    }
}