class Solution {
    void swap(int nums[], int i, int crtIdx){
        int temp = nums[i];
        nums[i] = nums[crtIdx];
        nums[crtIdx] = temp;
    }
    public int firstMissingPositive(int[] nums) {
        int i = 0;
        while(i < nums.length){
            int crtIdx = nums[i] - 1;
            if(nums[i] > 0 && nums[i] < nums.length && nums[i] != nums[crtIdx]){
                swap(nums, i, crtIdx);
            }
            else i++;
        }

        for(int j = 0; j < nums.length; j++){
            if(nums[j] != j+1) 
            return j+1;
        }
        return nums.length + 1;
    }
}