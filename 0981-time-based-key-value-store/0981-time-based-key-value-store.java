class TimeMap {
    record Pair(int timestamp,String value){}
    HashMap<String , List<Pair>> map = new HashMap<>();
    public TimeMap() {
      
    }
    
    public void set(String key, String value, int timestamp) {
          if(!map.containsKey(key)){
              map.put(key, new ArrayList<>());
          }
          
          List<Pair> list= map.get(key);
          list.add(new Pair(timestamp,value));
          
    }
    
    public String get(String key, int timestamp) {
         List<Pair> list = map.get(key);
         if(list==null){
            return "";
         }
            String res="";
            int low=0;
            int high=list.size()-1;
              while(low<=high){
                   int mid= low+(high-low)/2;
                   if(list.get(mid).timestamp()<=timestamp){
                    res = list.get(mid).value();
                    low=mid+1;
                   }
                   else{
                    high=mid-1;
                   }
        
                }
                return res;

        }
    }


/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */