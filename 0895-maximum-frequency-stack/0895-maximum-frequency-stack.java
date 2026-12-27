class FreqStack {
    HashMap<Integer,Integer> freq ;
    HashMap<Integer,Stack<Integer>> group;
    int maxcount;
    public FreqStack() {
        freq = new HashMap<>();
        group = new HashMap<>();
        maxcount = 0;
    }
    
    public void push(int val) {
        int f = freq.getOrDefault(val,0)+1;
        freq.put(val,f);
        if(!group.containsKey(f)){
           group.put(f,new Stack<>());
           
        }
         group.get(f).push(val);
         if(f>maxcount){
            maxcount = f;
         }
    }
    
    public int pop() {
        int x = group.get(maxcount).pop();
        freq.put(x, freq.getOrDefault(x,0)-1);
        if(group.get(maxcount).isEmpty()){
             maxcount--;
        }
        return x;
    }
}

/**
 * Your FreqStack object will be instantiated and called as such:
 * FreqStack obj = new FreqStack();
 * obj.push(val);
 * int param_2 = obj.pop();
 */