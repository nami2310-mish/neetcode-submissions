class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
    Map<String, List<String>>map=new HashMap<>();
    List<List<String>> result= new ArrayList<>();
        for(String str:strs){
           char[] chars= str.toCharArray();
           Arrays.sort(chars);
            String res=new String(chars);
            if(!map.containsKey(res)){
                map.put(res,new ArrayList<>());
            }
            map.get(res).add(str);
        }
        for(Map.Entry<String,List<String>> entry:map.entrySet()){
            result.add(entry.getValue());
        }
        return result;
    }
}
