class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low=1;
        int maxpile=0;
        for(int i=0;i<piles.length;i++){
            maxpile = Math.max(piles[i],maxpile);
        }
        int high=maxpile;
        
        while(low<high){
         int mid= low+(high-low)/2;
         long totalhours=0;
         for(int pile:piles){
            int hours= pile/mid;
            int leftover=pile%mid;
            if(leftover!=0){
                hours++;
            }
            totalhours+=hours;
         }
         if(totalhours<=h){
            high=mid;
         }
         else{
            low=mid+1;
         }
        }
        return low;



    }
}