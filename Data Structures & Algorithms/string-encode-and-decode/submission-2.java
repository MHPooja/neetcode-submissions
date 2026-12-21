class Solution {

    public String encode(List<String> strs) {
        for(int i=0;i<strs.size();i++){
            String x= strs.get(i);
            strs.set(i,"1#1"+x);
    
        }
        return String.join("", strs);
    }

    public List<String> decode(String str) {
         if (str.isEmpty()) return new ArrayList<>();
        String[] words = str.substring(3).split("1#1",-1);
        List<String> list = new ArrayList<>(Arrays.asList(words));
        return list;
    }
}
