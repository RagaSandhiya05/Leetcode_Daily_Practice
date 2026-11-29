// Minimum Moves to Equal Array Elements III
class Solution {
    public int minMoves(int[] nums) {
        int maxVal = nums[0];
        int sum = 0;
        for(int num : nums) {
            maxVal = Math.max(maxVal, num);
            sum = sum + num;
        }
        return maxVal * nums.length - sum;
    }
}