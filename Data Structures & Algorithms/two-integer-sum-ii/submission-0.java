class Solution {
    public int[] twoSum(int[] numbers, int target) {
        //Use the two pointers since the array is already sorted
        int left = 0;
        int right = numbers.length - 1;
        while(left < right){
            //If sum is less than target then move increase the number by moving pointer to right and vice versa
            if(numbers[left] + numbers[right] < target){
                left++;
            }else if(numbers[left] + numbers[right] > target){
                right--;
            }else{
                //Return the index in 1-indexed form
                return new int[] {left+1, right+1};
            }
        }
        return new int[] {};
    }
}
