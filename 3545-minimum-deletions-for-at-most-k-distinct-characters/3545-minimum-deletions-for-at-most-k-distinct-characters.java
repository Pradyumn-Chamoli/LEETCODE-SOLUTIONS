class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character , Integer>  map = new HashMap<>();
        for(char ch : s.toCharArray()){
            map.put(ch , map.getOrDefault(ch,0)+1);
        }

        if(map.size()==k){
            return 0;
        }

        int ans = 0;

        while(map.size()>k){
            int min = 16;
            char ch = 'a' ;
            for(Map.Entry<Character , Integer> entry : map.entrySet()){
                if(entry.getValue()<min){
                    min = entry.getValue();
                    ch = entry.getKey();
                }
            }
            ans += min;
            map.remove(ch);
        }

        return ans;
        
    }
}