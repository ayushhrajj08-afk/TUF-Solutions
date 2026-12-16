class Solution {
    public int sumOfUnique(int[] nums) {
        HashMap< Integer , Integer > hell=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int count=0;
            for(int j=0;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    count++;
                }
            }
            hell.put(nums[i],count);
        }
        int[] brr=new int[nums.length];
        for(int l=0;l<nums.length;l++){
            if(hell.get(nums[l])==1){
                brr[l]=nums[l];
            }
        }
        int result=0;
        for (int i = 0; i < brr.length; i++) {
            result+=brr[i];
        }
        return result;
    }
}