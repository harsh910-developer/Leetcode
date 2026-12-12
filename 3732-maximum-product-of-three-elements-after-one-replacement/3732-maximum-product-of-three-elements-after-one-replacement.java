class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);

        long M = 100_000L;
        long prodTwoLargest = (long) nums[n-1] * nums[n-2];
        long prodTwoSmallest = (long) nums[0] * nums[1];
        long prodEnds = (long) nums[0] * nums[n-1];

        long maxPairs = Math.max(
            Math.abs(prodTwoLargest), 
            Math.max(Math.abs(prodTwoSmallest), Math.abs(prodEnds))
        );
        return maxPairs * M;
    }
}