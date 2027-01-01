class Solution
 {
    public int findLengthOfLCIS(int[] nums) 
    {
        int count =1;
        int maxCount =1;
        int n = nums.length;
        for(int i=1;i<n;i++)
        {
            if(nums[i]>nums[i-1])
            {
                count++;
            }
            else
            {
                count=1;
            }

            maxCount = Math.max(count,maxCount);
        }
        return maxCount;
    }
}