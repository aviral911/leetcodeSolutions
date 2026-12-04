class Solution {
    public int maxArea(int[] height) {
     /*    int left = 0;
        int right = height.length - 1;
        int maxWater = 0;

        while (left < right) {
            int h = Math.min(height[left], height[right]);
            int width = right - left;
            int area = h * width;

            maxWater = Math.max(maxWater, area);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        } */

            int left =0;
            int    right = height.length-1;
            int max=0;
         while(left<right){
            int h=Math.min(height[left],height[right]);
            int wid=right-left;
            int area = h*wid;
            max = Math.max(area,max);
            if(height[left]<height[right]){
                left++;

            }

            else{
                right--;
            }
         }
        return max;
    }
}