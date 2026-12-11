class Solution {
    private int[][] t;
    public boolean check(String s,int i, int j){
        if(i>j){
            return true;
        }
        if(t[i][j]!=-1){
            return t[i][j]==1;
        }
        boolean res;
        if(s.charAt(i)==s.charAt(j)){
            res= check(s,i+1,j-1);
        }else{
            res=false;
        }
        t[i][j]=res?1:0;
        return res;
    }
    public int countSubstrings(String s) {
        int len=s.length();
        int count =0;
        t=new int[len][len];
        for(int[] row:t){
            Arrays.fill(row,-1);
        }
        for(int i=0;i<len;i++){
            for(int j=i;j<len;j++){
                if(check(s,i,j)){
                    count++;
                }
            }
        }
        return count;
    }
}
