class Solution {
    public int[] twoSum(int[] numbers, int target) {
        //Use the HashMap for storing array element as a KEY and it's 1-indexed as a Value
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < numbers.length; i++){
            int required = target - numbers[i];
            //If the required element is in the map then return the index else add the array element to map
            if(map.containsKey(required)){
                return new int[] { map.get(required), i + 1 };
            }
            map.put(numbers[i], i + 1);
        }
        return new int[] {};
    }
}
