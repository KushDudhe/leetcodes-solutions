class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int totalsum = 0;
        for(int i=0;i<k;i++) {
            totalsum += nums[i];
        }
        int maxsum = totalsum;
        for(int i=k;i<nums.length;i++) {
            totalsum += nums[i] - nums[i-k];
            maxsum = Math.max(maxsum,totalsum);
        }
        return (double)maxsum/k;
    }
}