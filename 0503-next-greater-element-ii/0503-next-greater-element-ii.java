class Solution {
    public int[] nextGreaterElements(int[] a) {
       int n=a.length;
       int [] ans=new int[n];
       Stack<Integer> stack=new Stack <>();
       Arrays.fill(ans,-1);
       for(int i=2*n-1;i>=0;i--)
       {
        int index=i%n;
        while(!stack.isEmpty() && stack.peek()<=a[index])
        {
            stack.pop();
        }
        if(!stack.isEmpty())
        {
            ans[index]=stack.peek();
        }
        stack.push(a[index]);
       }
        return ans;
    }
}