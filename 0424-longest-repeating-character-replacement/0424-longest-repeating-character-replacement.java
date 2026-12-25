class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        int l = 0;
        int maxLen = 0;
        int maxFreq = 0;
        for(int r=0; r<s.length(); r++){
            char rch = s.charAt(r);
            map.put(rch, map.getOrDefault(rch, 0) + 1);
            maxFreq = Math.max(maxFreq, map.get(rch));
            while((r-l+1) - maxFreq > k){
                char lch = s.charAt(l);
                map.put(lch, map.get(lch)-1);
                l++;
            }
            maxLen = Math.max(maxLen, r-l+1);
        }
        return maxLen;
    }
}