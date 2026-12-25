class Solution {
    public int trap(int[] arr) {
        int n = arr.length;
        int i = 0;
        int j = n-1;
        int leftMax = 0;
        int rightMax = 0;
        int water = 0;
        while(i < j){
            if(arr[i] < arr[j]){
                if(arr[i] >= leftMax){
                    leftMax = arr[i];
                }else{
                    water += leftMax - arr[i];
                }
                i++;
            }else{
                if(arr[j] >= rightMax){
                    rightMax = arr[j];
                }else{
                    water += rightMax - arr[j];
                }
                j--;
            }
        }
        return water;
    }
}