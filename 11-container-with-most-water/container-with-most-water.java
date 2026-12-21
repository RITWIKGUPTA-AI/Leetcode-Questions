class Solution {
    public int maxArea(int[] height) {
        int l=0;
        int h = height.length-1;
        int max =0;
        while(l<h){
            int diff = h-l;
            int check = Math.min(height[l],height[h])*diff;
            if(check>max){
                max = check;
            }
            if(height[l]>height[h]){
                h--;
            }else{
                l++;
            }
        }
        return max;

    }
}