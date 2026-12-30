class Solution {
    public int trap(int[] height) {
        if (height == null || height.length == 0 ){
            return 0;
        }

        //Two pointer approach
        int left = 0;
        int right = height.length - 1;

        //Track the maximum left height and maximum right height for current position
        int maxLeft = height[left];
        int maxRight = height[right];

        int waterStored = 0;
        while (left < right) {
            //Calulate the trap water for current position and update the ponters
            if ( height[left] <= height[right] ) {
                // This will avoids the negative value for current position
                maxLeft = Math.max(maxLeft, height[left]);
                waterStored += maxLeft - height[left++];
            } else {
                // This will avoids the negative value for current position
                maxRight = Math.max(maxRight, height[right]);
                waterStored += maxRight - height[right--];
            }
        }
        return waterStored;
    }

}
