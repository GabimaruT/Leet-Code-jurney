class Solution {
    public boolean canJump(int[] nums) {
        if(nums.length < 2) return true;
        int MaxIdx = 0;

        for(int i=0; i<nums.length; i++)
        {
            if(i > MaxIdx) return false;

            MaxIdx = Math.max(MaxIdx,(i + nums[i]));

        }

        if(MaxIdx >= nums.length - 1) return true;

        return false;
    }
}