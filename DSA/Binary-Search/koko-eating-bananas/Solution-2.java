class Solution {
    public int minimumRateToEatBananas(int[] nums, int h) {
   int n=nums.length;
   int low=1,high=findMax(nums);
   while(low<=high){
    int mid=low+(high-low)/2;
    long totalH=calculateTotalHours(nums,mid);
    if(totalH<=h){
        high=mid-1;
    }
    else{
        low=mid+1;
    }
   }
   return low;
    }
    private int findMax(int[]nums){
        int n=nums.length;
        int maxi=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            maxi=Math.max(maxi,nums[i]);
        }
        return maxi;
    }
    private long calculateTotalHours(int[]nums,int hourly){
        int n=nums.length;
        long totalH=0;
        for(int i=0;i<n;i++){
            totalH+=Math.ceil((double)nums[i]/(double)hourly);
        }
        return totalH;
    }
}