class Solution {
    public int removeDuplicates(int[] nums) {
        int count=nums.length;
        int i=0;
        while(i<=nums.length-2){
            if(nums[i]==nums[i+1]){
                count--;
            }
            else {
                nums[i + 1 - (nums.length - count)] = nums[i + 1];
            }
            i++;
        }
        return count;
    }
}