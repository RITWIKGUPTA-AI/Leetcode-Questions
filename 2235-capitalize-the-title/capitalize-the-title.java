class Solution {
    public String capitalizeTitle(String title) {
        String ans = "";
        String[] words = title.split(" ");

        for(int i = 0; i < words.length; i++) {
            String word = words[i];

            if(word.length() <= 2) {
                ans += word.toLowerCase();
            } else {
                ans += Character.toUpperCase(word.charAt(0));
                ans += word.substring(1).toLowerCase();
            }

            if(i < words.length - 1) {
                ans += " ";
            }
        }

        return ans;
    }
}