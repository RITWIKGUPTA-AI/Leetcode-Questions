class Solution {
    public String baseNeg2(int n) {
      Stack<Integer> st = new Stack<>();
        if(n == 0) {
            return "0";
        }
        while(n != 0) {
            int rem = n % 2;
            if(rem < 0) {
                rem += 2;
            }
            st.push(rem);
            n = (n - rem) / (-2);
        }
        String ans = "";
        while(st.size() > 0) {
            ans += st.pop();
        }
        return ans;
    }
}