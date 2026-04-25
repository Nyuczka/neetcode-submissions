class Solution {
    public int maxArea(int[] heights) {
       int mostWater = 0;
        int start = 0;
        int end = heights.length;
        while (start < end) {
            int startHeight = heights[start];
            int endHeight = heights[end - 1];
            if (startHeight < endHeight) {
                int currentWater = (end - 1 - start) * startHeight;
                if (currentWater > mostWater) {
                    mostWater = currentWater;
                }
                start++;
            } else {
                int currentWater = (end - 1 - start) * endHeight;
                if (currentWater > mostWater) {
                    mostWater = currentWater;
                }
                end--;
            }
        }
        return mostWater;
    }
}
