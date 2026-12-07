class Solution {
    public void rotate(int[] nums, int k) {
        if(nums.length <= 1) 
        return;
        int n = nums.length;
        k %= n;
        int left = 0;
        int right = nums.length-1;
        while (left < right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
        int i = 0;
        int j = k-1;
        while(i < j){
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
        int p = k; 
        int q = nums.length-1;
        while(p < q){
            int temp = nums[p];
            nums[p] = nums[q];
            nums[q] = temp;
            p++;
            q--;
        }
    }
}