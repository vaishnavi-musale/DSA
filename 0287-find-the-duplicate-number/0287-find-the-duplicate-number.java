class Solution {
    void swap(int nums[], int i, int crtIdx){
        int temp = nums[i];
        nums[i] = nums[crtIdx];
        nums[crtIdx] = temp;
    }
    public int findDuplicate(int[] nums) {
        int i = 0;
        while(i < nums.length){
            int crtIdx = nums[i] - 1;
            if(nums[i] != nums[crtIdx]){
                swap(nums, i, crtIdx);
            }
            else i++;
        }

        for(i = 0; i < nums.length; i++){
            if(i+1 != nums[i]) return nums[i];
        }
        return -1;
    }
}