class Solution {
    public int[] runningSum(int[] nums) {
        int i=0;
        while(i+1<=nums.length-1){
            nums[i+1]=nums[i+1]+nums[i];
            i++;
        }
        return nums;
    }
}