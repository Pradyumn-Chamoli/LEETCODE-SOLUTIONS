class Solution {
    private void solve(List<Integer> temp , List<List<Integer>> ans , int n , Set<Integer> set , int [] nums){

        if(temp.size()==n){
            ans.add(new ArrayList<>(temp));
            return;

        }

        for(int i=0 ; i<n ; i++){
            if(!set.contains(nums[i])){
                temp.add(nums[i]);
                set.add(nums[i]);
                solve(temp , ans , n , set , nums);
                temp.remove(temp.size()-1);
                set.remove(nums[i]);
            }

        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        Set<Integer> set = new HashSet<>(); 
        int n = nums.length;

        solve(temp , ans , n , set , nums);

        return ans;
        
    }
}