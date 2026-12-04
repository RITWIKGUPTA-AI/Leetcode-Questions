class Solution {
    public String reverseVowels(String s) {
        char[] ch = s.toCharArray();
        int left =0;
        int right = s.length()-1;
        while(left<right){

            while(left < right && !isVowels(s.charAt(left))) 
            {
                left++;
            }
            while(left < right && !isVowels(s.charAt(right))) 
            {
                right--;
            }
            if(left<right){
                char temp = ch[left];
                ch[left]=ch[right];
                ch[right]=temp;
                left++;
                right--;
            }
        }
        return new String(ch);
    }
    public static boolean isVowels(char ch1){
        return(ch1=='a'||ch1=='e'||ch1=='i'||ch1=='o'||ch1=='u'||ch1=='A'||ch1=='E'||ch1=='I'||ch1=='O'||ch1=='U');
    }
}