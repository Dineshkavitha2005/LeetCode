class Solution {
    public int minMoves(int[] nums) {
        int m=0;
        int s=0;
        for(int x: nums){
            m=Math.max(m,x);
            s=s+x;
        }
        return m*nums.length-s;
    }
}