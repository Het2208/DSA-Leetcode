import java.util.HashSet;

class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }

        int maxSequence = 0;

        for (int num : set) {
            // Check whether num is the start of a sequence
            if (!set.contains(num - 1)) {
                int count = 1;
                int current = num;

                while (set.contains(current + 1)) {
                    current++;
                    count++;
                }

                maxSequence = Math.max(maxSequence, count);
            }
        }

        return maxSequence;
    }
}