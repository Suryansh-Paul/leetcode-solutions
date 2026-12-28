class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols= matrix[0].length;
        int top = 0;
        int bot = rows-1;
        int midrow;
        while(top<=bot){
            midrow = top+(bot-top)/2;
            if(target< matrix[midrow][0]){
                bot=midrow-1;
            }
            else if( target>matrix[midrow][cols-1]){
                top=midrow+1;
            }
            else{
                int low=0;
                int high=cols-1;
                int mid;
                while(low<=high){
                    mid=low+(high-low)/2;
                    if(matrix[midrow][mid]==target){
                       return true;
                    }
                    else if(matrix[midrow][mid]<target){
                        low=mid+1;
                    }
                    else{
                        high=mid-1;
                    }
                }
                return false;
            }
        }
        return false;
    }
}