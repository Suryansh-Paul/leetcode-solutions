class Solution {
    public int search(int[] nums, int target) {
        int low=0;
        int high=nums.length-1;
        while(low<high){
            int mid = low+(high-low)/2;
            if(nums[mid]<nums[high]){
                high=mid;
            }
            else{
                low=mid+1;
            }
        }
        int min= low;
        if(target>=nums[min] && target<=nums[nums.length-1]){
            low= min;
            high=nums.length-1;
        }
        else{
            low=0;
            high=min-1;
        }
        while(low<=high){
            int mid2 = low+(high-low)/2;
            if(target==nums[mid2]){
                return mid2;
            }
            else if(target<nums[mid2]){
                high=mid2-1;
            }
            else{low=mid2+1;}
        }
        return -1;
    }
}