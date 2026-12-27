class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();

        //Sort the array. Can also use Arrays.sort(nums)
        for(int i = 0; i < nums.length - 1; i++){
            for(int j = 0; j < nums.length - 1 - i; j++){
                if(nums[j] > nums[j+1]){
                    int temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                }
            }
        }

        //Iterate throught the sorted array
        for(int i = 0; i < nums.length; i++){
            //Break if the element is greater than the zero as the remaining will also be greater than zero as array is sorted
            if(nums[i] > 0) break;
            //Skip the duplicate element for avoiding same triplet
            if(i > 0 && nums[i] == nums[i-1]) continue;
            //Value needed
            int target = -(nums[i]);
            //Two pointer for the remaining two element
            int left = i+1;
            int right = nums.length - 1;
            while(left < right){
                if(target < nums[left] + nums[right]){
                    right--;
                }else if(target > nums[left] + nums[right]){
                    left++;
                }else{
                    List<Integer> num = new ArrayList<>(List.of(nums[i], nums[left], nums[right]));
                    list.add(num);
                    left++;
                    right--;
                    //After a triplet continue finding another while skipping the duplicates
                    while(left < right && nums[left] == nums[left-1]){
                        left++;
                    }
                }
            }
        }
        return list;
    }
}
