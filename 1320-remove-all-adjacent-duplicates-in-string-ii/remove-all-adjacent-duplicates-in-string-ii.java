class Solution {
    public String removeDuplicates(String s, int k) {
        StringBuilder res = new StringBuilder();
        Stack<Character> st = new Stack<>();
        Stack<Integer> count = new Stack<>();
        for (char ch : s.toCharArray()) {
            int freq = 1;
            if (!st.isEmpty() && st.peek() == ch) {
                freq = count.peek() + 1;
            }
            st.push(ch);
            count.push(freq);
            if (freq == k) {
                for (int i = 0; i < k; i++) {
                    st.pop();
                    count.pop();
                }
            }
        }
        while (!st.isEmpty()) {
            res.append(st.pop());
        }
        return res.reverse().toString();
    }
}
