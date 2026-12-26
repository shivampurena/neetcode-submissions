class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int len = nums.length;
        int left = 0;
        int right = 0;
        List<List<Integer>> res = new ArrayList<>();

        Arrays.sort(nums);

        for(int i = 0; i < len; i++){

            if(nums[i] > 0){
                break;
            }

            if(i > 0 && nums[i] == nums[i-1]){
                continue;
            }

            left = i+1;
            right = len-1;

            while(left < right){
                int sum = nums[i] + nums[left] + nums[right];

                if(sum < 0){
                    left++;
                }
                else if(sum > 0){
                    right--;
                }
                else{

                    res.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;

                    while(left < right && nums[left] == nums[left-1]){
                        left++;
                    }

                    while(left<right && nums[right] == nums[right + 1]){
                        right--;
                    }
                    
                }
            }
        }
        return res;
    }
}
