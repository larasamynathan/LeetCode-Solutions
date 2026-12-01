class Solution {
    public int majorityElement(int[] a) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int ans=0;
        for(int n:a)
        {
            map.put(n,map.getOrDefault(n,0)+1);
        }
        for(int n:a)
        {
            int val=map.get(n);
            if(val> a.length/2)
            {

               return n;
            }
        }
        return 0;
    }
}
      