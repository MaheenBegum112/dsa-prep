class Solution {
    public void sortColors(int[] nums) {
        int zerocount=0;
        int onecount=0;
        int twocount=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]==0){
                zerocount++;
            }
            else if(nums[i]==1){
                onecount++;
            }
            else{
                twocount++;
            }
        }
        for(int i=0;i<n;i++){
            if(zerocount>0){
                nums[i]=0;
                zerocount--;
            }
            else if(onecount>0){
                nums[i]=1;
                onecount--;
            }
            else{
                nums[i]=2;
                twocount--;
            }
        }
    }
}