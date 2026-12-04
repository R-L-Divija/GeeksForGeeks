class Solution {
    public ArrayList<ArrayList<String>> anagrams(String[] arr) {
        // code here
        HashMap<String,ArrayList<String>>map=new HashMap<>();
        
        for(String s:arr){
            char c[]=s.toCharArray();
            Arrays.sort(c);
            String s1=new String(c);
            map.putIfAbsent(s1,new ArrayList<>());
            map.get(s1).add(s);
        }
        return new ArrayList<>(map.values());
    }
}