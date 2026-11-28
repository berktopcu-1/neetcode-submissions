class Solution {
    public int[] applyOperations(int[] nums) {

        for(int i = 0; i < nums.length -1 ; i++){
            if(nums[i] == nums[i+1]){
                nums[i] *= 2;
                nums[i+1] = 0;
            }
        }
        int counter = 0;
        int[] arr = new int[nums.length];
        Arrays.fill(arr,0);
        for(int i = 0 ; i < nums.length;i++){
            if(nums[i] != 0) {
                arr[counter] = nums[i];
                counter++;
            }
            
        }
        return arr;
    }
}
