class Solution {

    public List<Integer> getRow(int n) {
        List<Integer> res = new ArrayList<>();

        long ans = 1;
        res.add(1); 

        for (int i = 1; i <= n; i++) {
            ans = ans * (n - i + 1) / i;
            res.add((int) ans);
        }

        return res;
    }
}