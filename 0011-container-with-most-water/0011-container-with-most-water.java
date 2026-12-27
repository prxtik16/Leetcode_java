class Solution {
    public int maxArea(int[] height) {
    int currentArea=0,maxArea=0;
    int l=0,r=height.length-1;
    while(r>l){
        currentArea=Math.min(height[r],height[l])*(r-l);
        maxArea=Math.max(currentArea,maxArea);
        if(height[r]>height[l])l++;
        else r--;
    }
    return maxArea;
    }
}