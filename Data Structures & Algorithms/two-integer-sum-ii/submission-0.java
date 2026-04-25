class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int minPointer = 0;
        int maxPointer = numbers.length - 1;
        while (minPointer < numbers.length) {
            if (numbers[minPointer] + numbers[maxPointer] > target) {
                maxPointer--;
            }
            else if (numbers[minPointer] + numbers[maxPointer] < target) {
                minPointer++;
            } else {
                return new int[]{minPointer + 1, maxPointer + 1};
            }
        }
        return new int[]{};
    }
}
