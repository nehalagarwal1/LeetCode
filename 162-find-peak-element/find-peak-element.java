class Solution {
    public int findPeakElement(int[] nums) {
        int max=nums[0];
        int peak=0;
        for(int i=1;i<nums.length;i++){
            if(nums[i]>max){
                peak=i;
                max=nums[i];
            }
        }
        return peak;
    }
}