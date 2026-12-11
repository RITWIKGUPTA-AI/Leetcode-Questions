class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character , Integer> Hms = new HashMap<>();
        HashMap<Character , Integer> Hmt = new HashMap<>();
        for(char key : s.toCharArray()){
            if(Hms.containsKey(key)){
                int value = Hms.get(key);
                Hms.put(key,value+1);
            }
            else{
                Hms.put(key,1);
            }
        }
        for(char key : t.toCharArray()){
            if(Hmt.containsKey(key)){
                int value = Hmt.get(key);
                Hmt.put(key,value+1);
            }
            else{
                Hmt.put(key,1);
            }
        }
        return Hms.equals(Hmt);
    }
}