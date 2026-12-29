class Solution {
    private void solve(HashMap<Integer , Integer>mpp , List<Integer> temp , List<List<Integer>> ans 
    , int n){

        if(temp.size()==n){
            ans.add(new ArrayList<>(temp));
            return;
        }
        

        for(Map.Entry<Integer , Integer> entry : mpp.entrySet()){
            if(entry.getValue()==0){
                continue;
            }
            temp.add(entry.getKey());
            mpp.put(entry.getKey() , entry.getValue()-1);
            solve(mpp , temp , ans , n);
            temp.remove(temp.size()-1);
            mpp.put(entry.getKey() , entry.getValue()+1);

        }
    }
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        HashMap<Integer , Integer> mpp = new HashMap<>();
        int n = nums.length;

        for(int it : nums){
            mpp.put(it , mpp.getOrDefault(it , 0)+1);
        }

        solve(mpp , temp , ans , n );

        return ans;
        
    }
}