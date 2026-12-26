class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        HashMap<Integer, Integer> mpp = new HashMap<>();
        for(Integer it : bulbs){
            mpp.put(it , mpp.getOrDefault(it,0)+1);
        }

        for(Map.Entry<Integer , Integer> entry : mpp.entrySet()){
            if(entry.getValue()%2!=0){
                ans.add(entry.getKey());
            }
        }

        Collections.sort(ans);

        return ans;

        
    }
}