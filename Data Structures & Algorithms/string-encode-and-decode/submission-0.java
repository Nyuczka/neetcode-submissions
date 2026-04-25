class Solution {

    public String encode(List<String> strs) {
        StringBuilder result = new StringBuilder();
        for (String element : strs) {
            int length = element.length();
            String delimeter = "#";
            result.append(length).append(delimeter).append(element);
        }
        return result.toString();
    }

    public List<String> decode(String string) {
        List<String> result = new ArrayList<>();
        int i = 0 ;
        while(i < string.length()) {
            int j = i;
            while(string.charAt(j) != '#') {
                j++;
            }
            int length = Integer.parseInt(string.substring(i, j));
            i = j + 1;
            j = i + length;
            result.add(string.substring(i,j));
            i = j;
        }
        return result;
    }
}
