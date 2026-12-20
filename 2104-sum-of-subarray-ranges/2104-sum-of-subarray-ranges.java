class Solution {
    public long subArrayRanges(int[] nums) {
       long sum = 0;
        for(int i=0;i<nums.length;i++){
            int max = nums[i];
            int min = nums[i];
            for(int j=i;j<nums.length;j++){
                if(max<nums[j]){
                    max = nums[j];
                }
                if(min>nums[j]){
                    min = nums[j];
                }
                sum += (max-min);
            }
            
        }
         return sum;

    }
   
    
}