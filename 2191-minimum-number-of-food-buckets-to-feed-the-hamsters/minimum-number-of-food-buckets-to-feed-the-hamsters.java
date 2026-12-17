class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int count=0;
        for(int i=0;i<n;i++){
            char ch = hamsters.charAt(i);
            if(ch=='.' ){
                continue; 
            }
            if(i!=n-1 && hamsters.charAt(i+1)=='.'){
                count++;
                i+=2;
            }else if(i!=0 && hamsters.charAt(i-1)=='.'){
                count++;
                
            }else{
                return -1;
            }
        }
        return count;
    }
}