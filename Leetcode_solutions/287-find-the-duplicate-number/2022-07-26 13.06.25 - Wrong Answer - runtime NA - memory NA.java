class Solution {
    public int findDuplicate(int[] nums) {
    int slow=nums[0];
    int fast=nums[0];
    
    do{
        slow=nums[slow];
        fast=nums[nums[fast]];
        System.out.println(slow+ " : "+fast);
    }while(slow!=fast);
        return slow;
    }
}