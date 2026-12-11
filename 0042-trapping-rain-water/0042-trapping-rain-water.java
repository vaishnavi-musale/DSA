class Solution {
    public int trap(int[] height) {
        int leftMax = height[0], rightMax = height[height.length-1];
        int left[] = new int[height.length];
        int right[] = new int[height.length];
        for(int i = 0; i < height.length; i++){
            leftMax = Math.max(leftMax, height[i]);
            left[i] = leftMax;
        }
        for(int i = height.length-1; i >= 0; i--){
            rightMax = Math.max(rightMax, height[i]);
            right[i] = rightMax;
        }
        int sum = 0;
        for(int i = 0; i < height.length; i++){
            sum += Math.min(left[i], right[i]) - height[i];
        }
        return sum;
    }
}