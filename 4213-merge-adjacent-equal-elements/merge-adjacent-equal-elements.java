class Solution {
    public List<Long> mergeAdjacent(int[] nums) {
        Stack<Long> st = new Stack<>();
        for (int i = 0; i < nums.length; i++) {
            long x = nums[i];
            while (!st.isEmpty() && st.peek() == x) {
                x = x + st.pop();
            }
            st.push(x);
        }
        List<Long> ans = new ArrayList<>();
        for (long x : st) {
            ans.add(x);
        }
        return ans;
    }
}