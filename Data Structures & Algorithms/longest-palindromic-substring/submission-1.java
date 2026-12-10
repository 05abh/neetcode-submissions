
class Solution {
    private int[][] t;
    private boolean solve(String s,int i,int j){
        if(i>=j){
            return true;
        }
        if(t[i][j]!=-1){
            return t[i][j]==1;
        }
        boolean res;
        if(s.charAt(i)==s.charAt(j)){
            res= solve(s,i+1,j-1);
        }else{
            res=false;
        }
        t[i][j]=res?1:0;
        return res;
    }
    public String longestPalindrome(String s) {
        int len=s.length();
        int max=Integer.MIN_VALUE;
        int sp=0;

        t=new int[len+1][len+1];
        for(int[] row:t){
            Arrays.fill(row,-1);
        }
        for(int i=0;i<len;i++){
            for(int j=i;j<len;j++){
                if(solve(s,i,j)){
                    if(j-i+1>max){
                        max=j-i+1;
                        sp=i;
                    }
                }
            }
        }
        return s.substring(sp,sp+max);
    }
}
