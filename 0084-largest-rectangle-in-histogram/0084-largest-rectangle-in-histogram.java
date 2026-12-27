class Solution {
    public int largestRectangleArea(int[] heights) {
         int n= heights.length;
         int maxarea = 0;
         int curr;
         Stack<Integer> stack = new Stack<>();
         for(int i = 0; i <= n; i++){
            if(i==n){curr = 0 ;}
            else{curr = heights[i];}

            while(!stack.isEmpty() &&  curr < heights[stack.peek()]){
                int h = heights[stack.pop()];
                int width;
                if(stack.isEmpty()){
                     width = i;
                }
                else{
                    width = i-stack.peek()-1;
                }
                maxarea=Math.max(maxarea, h*width);
            }
            stack.push(i);
         }
         return maxarea;
    }
}