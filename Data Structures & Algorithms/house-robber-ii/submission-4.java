class Solution {
    public int rob(int[] nums) {
        if(nums.length == 1) return nums[0];
        return Math.max(robLine(Arrays.copyOfRange(nums, 0, nums.length - 1)), 
                robLine(Arrays.copyOfRange(nums, 1, nums.length)));
    }

    private int robLine(int[] nums) {
        int[] cache = new int[nums.length];
        return Math.max(rob(0, nums, cache), rob(1, nums, cache));
    }

    private int rob(int i, int[] nums, int[] cache) {
        if(i >= nums.length) return 0;
        if(cache[i] != 0) return cache[i];

        int sum = nums[i] + Math.max(rob(i + 2, nums, cache), rob(i + 3, nums, cache));
        cache[i] = sum;
        return sum;
    }
}
