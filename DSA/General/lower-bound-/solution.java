class Solution {
    public int lowerBound(int[] nums, int x) {
       int s=0;
       int end=nums.length-1;
       int mid;
       int ans=nums.length;
       while(end>=s){
        mid=s+(end-s)/2;
        if(nums[mid]>=x){
            ans=mid;
            end=mid-1;
        }
        else{
            s=mid+1;
        }
       }
       return ans;
    }
}
