class Solution {
    public int[] twoSum(int[] numbers, int target) {
        //Use the Binary Search method
        for(int i = 0; i < numbers.length - 1; i++){
            int left = i + 1;
            int right = numbers.length - 1;
            int required = target - numbers[i];

            //Two pointer and mid pointer
            while(left <= right){
                int mid = left + (right - left) / 2;
                //If mid element is the required
                if(numbers[mid] == required){
                    return new int[] {i + 1, mid + 1};
                }
                //If required is less than mid element, search from the mid + 1 element to right element 
                else if(numbers[mid] < required){
                    left = mid + 1;
                }
                //If required is more than mid element, search from the first to mid - 1 element 
                else{
                    right = mid - 1;
                }
            }
        }
        return new int[] {};
    }
}
