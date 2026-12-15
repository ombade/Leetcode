class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
          Arrays.sort(s);

          int ng = g.length;
          int ns = s.length;
          int r = 0;
           int l = 0;
           while(r < ng && l < ns  )
           {

            if(g[r] <= s[l])
            {
                r++;
                l++;
            }
            else
            {
                l++;
            }
           }
           return r;
        
    }
}