class Solution {
    public boolean solve(String s , int id , int open , int size ,int[][] memo)
    {
        if(memo[id][open] != -1 )
        {
            return (memo[id][open] == 1);
        }
        if(id == size)
        {
            return open == 0;
        }
        boolean ans = false;
        if(s.charAt(id) == '(')
        {
          ans |=  solve(s , id+1 , open+1, size,memo);
        }else if (s.charAt(id) == '*')
       {
             ans |=     solve(s , id+1 , open+1, size,memo);
           ans |=       solve(s , id+1 , open, size,memo);

                if(open > 0)
                {
                ans |=      solve(s , id+1 , open-1, size,memo);
                }
       }
       else {
         if(open > 0)
                {
                ans |=      solve(s , id+1 , open-1, size,memo);
                }
       }
     memo[id][open]= (ans) ? 1: 0;
     return ans;
    }
    public boolean checkValidString(String s) {
        int n = s.length()+2;
        int[][] memo = new int[n][n];
        for (int i = 0; i < memo.length; i++)
    for (int j = 0; j < memo[i].length; j++)
        memo[i][j] = -1;
        return solve(s ,0, 0, s.length() , memo);
        // Deque<Character> st = new ArrayDeque<>();
        // int openclose = 0;
        // int close = 0;
        // int star = 0;
    
        // for(char ch : s.toCharArray())
        // {
        //    if (ch == '(')
        //    {
        //     openclose++;
        //    }else if (ch == '*')
        //    {
        //     star++;
        //    }else{
        //     if(openclose < 0 && star > 0) openclose--;
        //     else if (openclose > 0 )openclose--;
        //     else{
        //         return false;
        //     }
           
        //    }

        // }
        // if(openclose == 0 || (openclose + star == 0)|| openclose - star == 0 )
        // {
        //     return true ;
        // }
        // return false;
    }
}