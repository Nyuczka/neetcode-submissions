class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        List<List<String>> result = new ArrayList<>();
        for (String str : strs) {
            String sorted = sort(str);
            List<String> values = new ArrayList<>();
            if (map.containsKey(sorted)) {
                values = map.get(sorted);
            }
            values.add(str);
            map.put(sorted, values);
        }
        for (Map.Entry<String, List<String>> stringListEntry : map.entrySet()) {
            result.add(stringListEntry.getValue());
        }

        return result;
    }

    private String sort(String s) {
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }
}
