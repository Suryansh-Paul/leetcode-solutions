class Solution {
    //helper func
      public boolean canFit(int[] nums, int x , int ksort){
            int sum=0;
            int count=1;
            for(int num : nums){
                if(num+sum>x){
                   count++;
                   sum=0;
                }
                sum+=num;
            }
            return count<=ksort;
        }
    public int splitArray(int[] nums, int k) {
        int sums=0;
        int maxnum=0;
            if(nums.length<k){
                return 0;
            }
           for(int i=0;i<nums.length;i++){
               maxnum=Math.max(nums[i],maxnum);
               sums+=nums[i];
           }
           int low=maxnum;
           int high=sums;
           int ans =0;
           while(low<=high){
            int mid=low+(high-low)/2;
            if(canFit(nums,mid,k)==true){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
           }
          return ans; 
    }
}