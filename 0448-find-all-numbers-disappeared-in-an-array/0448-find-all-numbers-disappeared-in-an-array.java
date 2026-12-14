class Solution {
    void swap(int nums[], int i, int crtIdx){
        int temp = nums[i];
        nums[i] = nums[crtIdx];
        nums[crtIdx] = temp;
    }
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> list = new ArrayList<>(); 
        int i = 0;
        while(i < nums.length){
            int crtIdx = nums[i] - 1;
            if(nums[i] != nums[crtIdx]){
                swap(nums, i, crtIdx);
            }
            else i++;
        }
        for(int j = 0; j < nums.length; j++){
            if(j+1 != nums[j]) list.add(j+1);
        }
        return list;
    }
}