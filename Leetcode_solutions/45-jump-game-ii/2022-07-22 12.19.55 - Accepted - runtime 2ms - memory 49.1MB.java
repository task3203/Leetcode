class Solution {
    public int jump(int[] nums) {
     
        int cr=0;
        int mr=0;
        int jumps=0;
        for(int i=0;i<nums.length-1; i++){
            if(i+nums[i]>mr){
                mr=i+nums[i];
            }
            if(i==cr){
                jumps++;
                cr=mr;
            }
        }
        return jumps;
    }
    
}
