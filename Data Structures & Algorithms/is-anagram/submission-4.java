class Solution {
    public boolean isAnagram(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (m!=n)
        return false;
        HashMap<Character ,Integer> map = new HashMap<>();
        HashMap<Character ,Integer> set = new HashMap<>();
        for (int i=0;i<n;i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
            set.put(t.charAt(i),set.getOrDefault(t.charAt(i),0)+1);   
        }
        return map.equals(set);
    }
}
