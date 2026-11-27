class Solution {
    int[] ans=new int[101];

    public int rob(int[] nums) {
        int n=nums.length;
        Arrays.fill(ans,-1);
        return solve(nums,0,n);
        
    }
    public int solve(int[] nums, int start, int end ){
        if(start>=end){
            return 0;
        }

        if(ans[start]!=-1){
            return ans[start];
        }
        int steal=nums[start]+solve(nums,start+2,end);
        int skip=solve(nums,start+1,end);
        return ans[start]=Math.max(steal,skip);
    }
}
