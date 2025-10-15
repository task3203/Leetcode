class Solution {
    public int findPeakElement(int[] nums) {
        int l=0;
        int h=nums.length-1;
        int mid;
        
            while(l<h){
                mid=l+(h-l)/2;
                if(nums[mid+1]<nums[mid]){
                    h=mid;
                }
                else{
                    l=mid+1;
                }
            }
        
        return l;
    }
}