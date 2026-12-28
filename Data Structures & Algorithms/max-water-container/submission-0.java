class Solution {
    public int maxArea(int[] heights) {
        //Use the two pointer approach for maximum water
        int left = 0;
        int right = heights.length - 1;
        int max_amount = Integer.MIN_VALUE;

        while(left < right){
            int width = right - left;
            int amount = width * Math.min(heights[left], heights[right]);
            max_amount = Math.max(max_amount, amount);
            //Move the pointer with less height of the bar
            if(heights[left] < heights[right]){
                left++;
            }else{
                right--;
            }
        }

        return max_amount;
    }
}
