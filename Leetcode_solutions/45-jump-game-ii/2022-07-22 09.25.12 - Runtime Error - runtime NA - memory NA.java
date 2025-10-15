class Solution {
    public int jump(int[] nums) {
        int count=0;
    int i=0;
        int max=1;
       for(i=0; i<nums.length; i++){
        nums[i]=Math.max(nums[i], nums[i+1]);
        while(i!=nums.length-1){
            System.out.println(nums[i]);
            System.out.println(nums[i+1]);
            i=i+nums[i];
             
            System.out.println(i);
            count++;
           
        }
        }
      return count;
    }
}

//23014
//i=0 0+2 = 2
//i=2 2+0=2
//