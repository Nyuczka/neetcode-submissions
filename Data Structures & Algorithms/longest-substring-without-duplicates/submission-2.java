class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxSubstring = 0; 
        int subString = 0;
        int left = 0; 
        int right = 0;
        Set<Character> set = new HashSet<>();
        while(right < s.length()) {
            if(!set.contains(s.charAt(right))) {
                set.add(s.charAt(right));
                subString++;
                if(subString >= maxSubstring) {
                    maxSubstring = subString;
                }
                right++;
            }
            else {
                set.remove(s.charAt(left)); 
                left++;
                subString--;
            }

        }
        return maxSubstring;
    }
}

