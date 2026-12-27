class Solution {

    public boolean isSpliitingPossible(int[] nums , int barrier , int k){
        int Arrayss = 1;
        long elements = 0;
        for(int i : nums){
            if (i > barrier) {
                return false;
            }
        
            if(elements + i > barrier){
                Arrayss += 1;
                elements = i;
            }
            else{
                elements += i;
            }
        }
        return Arrayss <= k;
    }

    public int splitArray(int[] nums, int k) {
        int low = Arrays.stream(nums).min().getAsInt();
        int high = Arrays.stream(nums).sum();
        int res = -1;
        while(low <= high){
            int mid = low + (high - low) / 2;
            if(isSpliitingPossible(nums , mid , k)){
                res = mid;
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return res;
    }
}