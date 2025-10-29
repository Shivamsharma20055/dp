import java.util.*;
import java.io.*;
class editdistance {
    static int dp[][];
    public static void main(String[] args)throws IOException {
        Scanner s=new Scanner(System.in);
        String S=s.next();
        String t=s.next();
        dp=new int[S.length()+1][t.length()+1];
        // for(int rows[]:dp){
        //     Arrays.fill(rows,-1);
        // }
        for(int i=0;i<dp.length;i++){
            dp[i][0]=i;
        }
        for(int i=0;i<dp[0].length;i++){
            dp[0][i]=i;
        }
        System.out.println(Solve2(S,t,dp.length,dp[0].length));
      
    }
    public static int Solve(String s,String t,int i,int j){
        if(i>=s.length()) return t.length()-j;
        if(j>=t.length()) return s.length()-i;
        if(dp[i][j]!=-1) return dp[i][j];
        if(s.charAt(i)==t.charAt(j)){
            return dp[i][j]=Solve(s,t,i+1,j+1);
        }
        else{
            int add=Solve(s,t,i,j+1);
            int remove=Solve(s,t,i+1,j);
            int replace=Solve(s,t,i+1,j+1);
            return dp[i][j]=1+Math.min(add,Math.min(remove,replace));
            
            
        }
    }
    public static int Solve2(String s,String t,int n,int m){
        for(int i=1;i<n;i++){
            for(int j=1;j<m;j++){
                if(s.charAt(i-1)==t.charAt(j-1)){
                    dp[i][j]=dp[i-1][j-1];
                }
                else{
                    dp[i][j]=1+Math.min(dp[i-1][j],Math.min(dp[i][j-1],dp[i-1][j-1]));
                }
            }
        }
        return dp[n-1][m-1];
        
    }
}