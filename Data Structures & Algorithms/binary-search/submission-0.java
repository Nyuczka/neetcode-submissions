class Solution {
    public int search(int[] nums, int target) {
        int first = 0;
        int last = nums.length - 1;
        // [-1,0,2,4,6,8] , target = 4
        while(first <= last) {
            int mid = (first + last)/2;
            if(nums[mid] == target) {
                return mid;
            }
            else if(nums[mid] < target) {
                first = mid + 1;
            }
            else {
                last = mid -1;
            }
        }
        return -1;
    }
}
