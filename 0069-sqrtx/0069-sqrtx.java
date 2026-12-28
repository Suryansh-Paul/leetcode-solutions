class Solution {
    public int mySqrt(int x) {
        int low =0;
        int high=x;
        int mid;
        while(low<high){
            mid= high-(high-low)/2;
           long sqrt=(long)mid*mid;
            if(sqrt==x){
                return mid;
            }
            else if(sqrt<x){
                low=mid;
            }
            else{
                high=mid-1;
            }
        }
        return low;
    }
}