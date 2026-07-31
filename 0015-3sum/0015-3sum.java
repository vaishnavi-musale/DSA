class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        ArrayList <List<Integer>> list = new ArrayList <> ();
        Arrays.sort(nums);
        for(int i = 0; i < nums.length - 2; i++){
            if(i != 0 && nums[i-1] == nums[i]) continue;
            int j = i+1, k = nums.length - 1;
            while(j < k){
                int sum = nums[i]+nums[j]+nums[k];
                if(sum == 0){
                    list.add(Arrays.asList(nums[i],nums[j],nums[k]));
                    j++;
                    k--;
                    while(j < k && nums[j-1] == nums[j]) j++;
                    while(j < k && nums[k+1] == nums[k]) k--;
                }
                else if(sum < 0) j++;
                else k--;
            }
        }
        return list;
    }
}