class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
         List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int leftPointer = i + 1;
            int rightPointer = nums.length - 1;
            while (leftPointer < rightPointer) {
                if (nums[leftPointer] + nums[rightPointer] + nums[i] > 0) {
                    rightPointer--;
                } else if (nums[leftPointer] + nums[rightPointer] + nums[i] < 0) {
                    leftPointer++;
                } else {
                    result.add(Arrays.asList(nums[i], nums[leftPointer], nums[rightPointer]));
                    leftPointer++;
                    rightPointer--;
                    while(nums[leftPointer] == nums[leftPointer - 1] && leftPointer < rightPointer) {
                        leftPointer++;
                    }
                }
            }
        }
        return result;
    }
}
