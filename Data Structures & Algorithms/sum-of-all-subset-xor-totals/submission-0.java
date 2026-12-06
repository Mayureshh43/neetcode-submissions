class Solution {
    public int subsetXORSum(int[] nums) {
        return subsetSum(0,nums.length,nums,0);
    }
    private int subsetSum(int i, int n, int[] nums, int sum){
        if(i==n) return sum;
        int pick= subsetSum(i+1,n,nums,sum^nums[i]);
        int notPick=subsetSum(i+1,n,nums,sum);
        return pick+notPick;
    }
}