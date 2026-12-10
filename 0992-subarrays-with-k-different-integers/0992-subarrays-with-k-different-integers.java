class Solution {
    public int subarraysWithKDistinct(int[] a, int k) {
        return atMost(a,k)-atMost(a,k-1);
    }

        private int atMost (int [] a,int k)
        {
            int left=0;
            int count=0;
            HashMap<Integer,Integer> map=new HashMap<>();
            for(int right=0;right<a.length;right++)
            {
                map.put(a[right],map.getOrDefault(a[right],0)+1);
                while(map.size()>k)
                {
                map.put(a[left], map.get(a[left])-1);
                 if(map.get(a[left])== 0)
                    {
                        map.remove(a[left]);
                    }
                    left++;
                }
                count=count+right-left+1;
            }
            return count;
        }
        
    
}