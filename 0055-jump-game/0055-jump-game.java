class Solution {
    public boolean canJump(int[] nums) {
        int maxx = 0;
        for(int i = 0 ; i< nums.length ; i++ )
        {
            if(maxx < i) return false;
            else{
                maxx = Math.max(maxx , i+nums[i]);
            }
        }
        return true;
        
    }
}