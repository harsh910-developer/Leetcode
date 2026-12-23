class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int res = 0;
        for(int num : nums){
            set.add(num);
        }

        for(int num : set){
            if(!set.contains(num - 1)){
                int cnt = 1;
                int curr = num + 1;
                while(set.contains(curr)){
                    cnt++;
                    curr++;
                }
                res = Math.max(res, cnt);
            }
        }
        return res;
    }
}