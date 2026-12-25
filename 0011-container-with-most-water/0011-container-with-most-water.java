class Solution {
    public int maxArea(int[] height) {
        int l=0; 
        int  r= height.length-1;
        int maxA = Integer.MIN_VALUE;

        while(l<r){
            int area = Math.min(height[r],height[l])*(r-l);
            if(height[l] < height[r]){
                l++;
            }else{
                r--;
            }
            maxA = Math.max(maxA,area);
        }
        return maxA;
        
    }
}