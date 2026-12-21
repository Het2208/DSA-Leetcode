class Solution {
    public List<Integer> majorityElement(int[] nums) {
        
        List<Integer> ans = new ArrayList<>();

        int vote1 = 0;
        int vote2 = 0;

        int candidate1 = Integer.MIN_VALUE;
        int candidate2 = Integer.MIN_VALUE;

        // Phase 1: Find potential candidates
        for (int i : nums) {

            if (vote1 == 0 && i != candidate2) {
                vote1 = 1;
                candidate1 = i;
            }
            else if (vote2 == 0 && i != candidate1) {
                vote2 = 1;
                candidate2 = i;
            }
            else if (i == candidate1) {
                vote1++;
            }
            else if (i == candidate2) {
                vote2++;
            }
            else {
                vote1--;
                vote2--;
            }
        }

        // Phase 2: Verify candidates
        vote1 = 0;
        vote2 = 0;

        for (int i : nums) {
            if (i == candidate1) vote1++;
            else if (i == candidate2) vote2++;
        }

        int threshold = nums.length / 3;

        if (vote1 > threshold) ans.add(candidate1);
        if (vote2 > threshold) ans.add(candidate2);

        return ans;
    }
}