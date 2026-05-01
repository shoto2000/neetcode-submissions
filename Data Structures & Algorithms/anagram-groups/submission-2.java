class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map = new HashMap<>();

        for(String str:strs){
            String ss = convertToSortedString(str);
            List<String> list = map.getOrDefault(ss,new ArrayList<>());
            list.add(str);
            map.put(ss,list);
        }

        List<List<String>> ans = new ArrayList<>();

        for(String ss:map.keySet()){
            ans.add(map.get(ss));
        }

        return ans;
    }

    String convertToSortedString(String str){
        char[] chr = str.toCharArray();
        Arrays.sort(chr);
        return new String(chr);
    }
}