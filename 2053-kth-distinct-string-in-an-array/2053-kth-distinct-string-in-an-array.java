class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> mpp = new LinkedHashMap<>();

        for(String it : arr){
            mpp.put(it , mpp.getOrDefault(it , 0)+1);
        }

        StringBuilder sb = new StringBuilder();

        int i=0;
        for(Map.Entry<String,Integer> entry : mpp.entrySet()){
            if(entry.getValue()==1){
                i++;
                if(i==k){
                    sb.append(entry.getKey());
                }
            }
        }

        return sb.toString();
        
    }
}