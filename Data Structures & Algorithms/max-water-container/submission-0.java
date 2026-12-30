class Solution {
    public int maxArea(int[] heights) {
        int left=0;
        int right=heights.length-1;
        int maxarea=0;
        while(left<right){
            int width=right-left;
            int currh=Math.min(heights[left],heights[right]);
            int area=width*currh;
            if(area>maxarea)
            maxarea=area;
           if(heights[left]<heights[right])
           left++;
           else 
           right--;
        }
return maxarea;
    }
}
