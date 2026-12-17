class Solution {
    public int removeDuplicates(int[] nums) {
        int left =0;
        int right =1;
        int k=1;
        while(left < nums.length && right< nums.length){
            if(nums[left]==nums[right]){
                right++;
            }
            else{
                k++;
                left++;
                nums[left]=nums[right];
                right++;
            }
        }
        return k;
        
    }
}