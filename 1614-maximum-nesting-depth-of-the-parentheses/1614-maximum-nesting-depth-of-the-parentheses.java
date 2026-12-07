class Solution {
    public int maxDepth(String s) {

        int maxdept = 0;
        int cnt = 0;
        for(char ch : s.toCharArray())
        {
            if(ch == '(')
            {
                cnt++;
                maxdept = Math.max(maxdept, cnt);
            }
            else if(ch == ')')
            {
                cnt--;
            }
        }
        return maxdept;
        
    }
}