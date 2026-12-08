class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max=0;
        int count=0;
        int maxcount=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==1){
                count++;
            }
            else{
                if(nums[i]!=1){
                    max=count;
                    if(maxcount<max){
                        maxcount=max;
                    }
                    count=0;
                }
            }

        }
                    if(count>maxcount){
                maxcount=count;
            }
            return maxcount;
    }
}