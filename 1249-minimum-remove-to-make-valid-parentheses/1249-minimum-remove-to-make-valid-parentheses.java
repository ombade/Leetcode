class Solution {
    public String minRemoveToMakeValid(String s) {
        // Deque<Integer> st = new ArrayDeque<>();
        // Set<Integer> removeindex = new HashSet<>();
        // for(int i = 0; i< s.length(); i++)
        // {
        //     if(s.charAt(i) == '(')
        //     {
        //         st.push(i);
        //     }
        //     else if (s.charAt(i) == ')')
        //     {
        //         if(!st.isEmpty()) st.pop();
        //         else{
        //             removeindex.add(i);;
        //         }
        //     }
        // }
        // while(!st.isEmpty())
        // {
        //     removeindex.add(st.peek());
        //     st.pop();
        // }
        // StringBuilder result = new StringBuilder();
        // for (int i = 0; i< s.length(); i++)
        // {
        //     if(!removeindex.contains(i))
        //     {
        //         result.append(s.charAt(i));
        //     }
        // }
        // return result.toString();
        StringBuilder Result = new StringBuilder();
int open = 0;
        for(char ch : s.toCharArray())
        {
            if ( ch == '(')
            {
                open++;
                Result.append(ch);
            }
            else if(ch == ')' )
            { 
                if (open > 0)
                {
                open--;
      Result.append(ch);
                }
            }
            else{
                  Result.append(ch);
            }
        }
         StringBuilder fResult = new StringBuilder();
        for(int i = Result.length()-1 ; i >= 0 ; i-- )
        {
            if(Result.charAt(i) == '(' && open > 0)
            {
                // fResult.append(Result.charAt(i));
                open--;
            }else{
                fResult.append(Result.charAt(i));
            }
        }
        return fResult.reverse().toString();
        
    }
}