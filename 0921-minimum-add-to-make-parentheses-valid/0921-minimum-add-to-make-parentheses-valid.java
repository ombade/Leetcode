class Solution {
    public int minAddToMakeValid(String s) {
      Deque<Character> st = new ArrayDeque<>();
      int size = 0;
      int close = 0;
      for(char ch : s.toCharArray())
      {
        if(ch == '(')
        {
            size++;
        }
        else{
            if (ch == ')' && size > 0)
            {
                size--;
            }
            else{
                close++;
            }
        }
      }  
      return size + close;
    }
}