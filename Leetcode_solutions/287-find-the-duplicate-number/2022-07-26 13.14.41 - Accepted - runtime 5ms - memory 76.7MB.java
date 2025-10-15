class Solution {
    public int findDuplicate(int[] nums) {
    int slow=nums[0];
    int fast=nums[0];
    
    do{
        slow=nums[slow];
        fast=nums[nums[fast]];
        
    }while(slow!=fast);
    fast=nums[0];
        while(slow!=fast){
            slow=nums[slow];
            fast=nums[fast];
            
        }
        return slow;
    }
}

// When the array of n size contains n elements, there is a possibility of cycle.
//for eg if the array size is 10 with 10 eleements, using pointer algorithms there is a possibility of cycle.
//suppose u need to find 5, and using 2 pointers u can find it as the array does not contain elements larger than the size of array. so there is possibility that pointers will keep rotating in the arrray.