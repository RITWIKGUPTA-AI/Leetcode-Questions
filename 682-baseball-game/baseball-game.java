class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> St = new Stack<>();
        for(int i=0;i<operations.length;i++){
            if(operations[i].equals("+")){
                int a = St.pop();
                int b = St.peek();
                St.push(a);
                St.push(a + b);
            }else if (operations[i].equals("C")){
                St.pop();
            }else if(operations[i].equals("D")){
                St.push(St.peek()*2);
            }
            else {
                St.push(Integer.valueOf(operations[i]));
            }
        }
        int sum = 0;
        while (!St.isEmpty()) {
            sum += St.pop();
        }
        return sum;
    }
}