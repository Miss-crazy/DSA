class Solution {
    public int maxSubArray(int[] nums) {
        int maxi = Integer.MIN_VALUE , sum = 0;

        for(int i=0;i<nums.length;i++){
            sum = Math.max(sum+nums[i] , nums[i]);
            maxi = Math.max(maxi , sum);
        }
        return maxi;
    }
}