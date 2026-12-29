class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int sum=0;
        int maxweight=0;
        for(int i=0;i<weights.length;i++){
            maxweight=Math.max(weights[i],maxweight);
            sum+=weights[i];
        }
        int low=maxweight;
        int high=sum;
       
        while(low<high){
           int mid=low+(high-low)/2;
            int daysneeded=1;
            int load=0;
            for(int weight:weights){
                if(load+weight<=mid){
                    load+=weight;
                }
                else{
                   load=weight;
                   daysneeded++;
                }
            
            }
               if(daysneeded<=days) {
                  high=mid;
               }
               else{
                  low=mid+1;
               }
        }
        return low;
    }
}