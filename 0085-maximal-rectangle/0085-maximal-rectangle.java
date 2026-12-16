class Solution {
    public int maximalRectangle(char[][] m) {
        int r=m.length;
        int c=m[0].length;
        int [] heights=new int[c];
        int maxarea=0;
        for(int i=0;i<r;i++)
        {  //Build Histogram heights
            for(int j=0;j<c;j++)
            {
                if(m[i][j]=='1')
                {
                    heights[j]++;
                }
                else
                {
                    heights[j]=0;
                }
            }
            // Find largest rectangle in histogram
            Stack <Integer> st=new Stack<>();
            for(int j=0;j<=c;j++)
            {
                while(!st.isEmpty() && (j==c || heights[st.peek()]>=heights[j]))
                {
                    int height=heights[st.pop()];
                    int width;
                    if(st.isEmpty())
                    {
                        width=j;
                    }
                    else
                    {
                        width=j-st.peek()-1;
                    }
                    int area=height* width;
                    maxarea=Math.max(maxarea,area);
                }
                if(j<c)
                {
                    st.push(j);
                }
            }
        }
        return maxarea;
    }
}