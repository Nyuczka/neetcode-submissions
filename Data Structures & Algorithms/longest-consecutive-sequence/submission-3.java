class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numbers = new HashSet<>();
        for (int num : nums) {
            numbers.add(num);
        }
        int sequence = 0;
        for (int num : nums) {
            if (!numbers.contains(num - 1)) {
                int length = 1;
                while (numbers.contains(num + length)) {
                    length++;
                }
                sequence = Math.max(sequence, length);
            }
        }

        return sequence;
    }
}
