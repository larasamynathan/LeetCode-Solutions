class Solution {
    public int[] topKFrequent(int[] a, int k) {
        // Step 1: Count frequency
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int n:a)
        {
            map.put(n,map.getOrDefault(n,0)+1);

        }
         // Step 2: Create buckets
        List<Integer>[] bucket=new List[a.length+1];
        for(int n:map.keySet())
        {
            int freq=map.get(n);
            if(bucket[freq]==null)
            {
                bucket[freq]=new ArrayList<>();
            }
            bucket[freq].add(n);
        }
        // Step 3: Get top K frequent elements
        int index=0;
        int res[]=new int[k];
        for(int i=bucket.length-1;i>=1;i--)
        {
            if(bucket[i]!=null)
            {
                for(int n:bucket[i])
                {
                    res[index++]=n;
                    if(index==k)
                    {
                        return res;
                    }
                }
            }
        }
        return res;
    }
}