class Solution {
    public boolean isPalindrome(String s) {
       s = s.replaceAll("[^\\p{Alnum}]+", "").toLowerCase();
        for(int i = 0 ; i < s.length(); i++) {
            if(s.charAt(i) != s.charAt(s.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }
}
