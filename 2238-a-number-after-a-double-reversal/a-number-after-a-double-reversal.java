class Solution {
    public boolean isSameAfterReversals(int num) {
        int rev1=0;
        int original =num;
        while(num>0){
            int digit = num%10;
            rev1= rev1*10+digit;
            num=num/10;
        }
        int rev2 =0;
        while(rev1>0){
            int digit1=rev1%10;
            rev2=rev2*10+digit1;
            rev1=rev1/10;
        }
        return original==rev2;
    }
}