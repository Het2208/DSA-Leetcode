class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int floor = (nums.length) / 3;
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int i : nums){
            map.put(i , map.getOrDefault(i , 0) + 1);
            if(map.get(i) == floor + 1){
                ans.add(i);
            }
            if(ans.size() == 2){
                break;
            }
        }
        return ans;
    }
}