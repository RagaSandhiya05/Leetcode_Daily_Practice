// Minimum Moves to Equal Array Elements II
class Solution {
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int median = nums[nums.length / 2];
        long moves = 0;
        for(int num : nums) {
            moves = moves + Math.abs(num - median);
        }
        return (int) moves;
    }
}
       