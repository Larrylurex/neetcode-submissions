class Solution {
    public int maxSubArray(int[] nums) {
        int total = 0;
        int max = -10001;
        for(int num: nums) {
            total += num;
            max = Math.max(max, total);
            if( total <=0) {
                total = 0;            
            }
        }
        return max;
    }
}
