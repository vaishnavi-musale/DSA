class Solution {
    void swap(int nums[], int i, int crtIdx){
        int temp = nums[i];
        nums[i] = nums[crtIdx];
        nums[crtIdx] = temp;
    }
    public int[] findErrorNums(int[] nums) {
        int arr[] = new int[2];
        int i = 0;
        while(i < nums.length){
            int crtIdx = nums[i] - 1;
            if(nums[i] != nums[crtIdx]){
                swap(nums, i, crtIdx);
            }
            else i++;
        }
        for(i = 0; i < nums.length; i++){
            if(i+1 != nums[i]){
                arr[0] = nums[i];
                arr[1] = i+1;  
            }
        }
        return arr;
        
    }
}