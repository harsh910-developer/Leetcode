class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] ans = new int[2];
        HashMap<Integer, Integer> mp = new HashMap<>(); 
        for(int i=0; i<nums.length; i++){
            int c = target - nums[i];
            if(mp.containsKey(c)){
                ans[0] = mp.get(c);
                ans[1] = i;
            }
            mp.put(nums[i], i);
        }
        return ans;
    }
}