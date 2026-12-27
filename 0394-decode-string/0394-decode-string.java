class Solution {
    public String decodeString(String s) {
        Stack<Integer> num = new Stack<>();
        Stack<StringBuilder> str = new Stack<>();
        int k=0;
        StringBuilder curr = new StringBuilder();
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
               k = k * 10 + (ch - '0');

            }
            else if(ch=='['){
                num.push(k);
                str.push(curr);
                k=0;
                curr = new StringBuilder();
            }
            else if(ch==']'){
               
                int repeat = num.pop();
                StringBuilder prev = str.pop();
                for(int i=0;i<repeat;i++){
                    prev.append(curr);
                }
                curr = prev;
            }
            else{
                curr.append(ch);
            }
        }
        return curr.toString();
    }

}