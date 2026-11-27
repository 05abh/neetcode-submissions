class Solution {
    int[] arr=new int[46];
    public int climbStairs(int n) {
        Arrays.fill(arr,-1);
        return solve(n);
        
    }
    public int solve(int n){
        if(n==0){
            return 1;
        }
        if(n<0){
            return 0;
        }
        if(arr[n]!=-1){
            return arr[n];
        }
        int step_one=solve(n-1);
        int step_two=solve(n-2);

        return arr[n]=step_one+step_two;
    }
}
