class Solution {
    public int maxArea(int[] height) {
        int ma = 0;
        int n = height.length;
        int i = 0;
        int j = n - 1;
        while(i < j){
            int w = j - i;
            int h = Math.min(height[i], height[j]);
            ma = Math.max(ma, w*h);

            if(height[i] < height[j]){
                i++;
            }else{
                j--;
            }
        }
        return ma;
    }
}