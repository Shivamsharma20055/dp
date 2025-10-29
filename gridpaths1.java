import java.util.*;
class gridpaths1  {
   static  long dp[][]=new long[1001][1001];
   static int mod=1000000007;
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        char arr[][]=new char[n][n];
        for(int i=0;i<n;i++){
            String str=s.next();
            for(int j=0;j<n;j++){
                arr[i][j]=str.charAt(j);
            }
        }
        // for(long rows[]:dp){
        //     Arrays.fill(rows,-1);
        // }
        dp[n][n]=1;
        Solve2(arr,n);
        System.out.println(dp[1][1]);
    }
    public static long Solve(char arr[][],int n,int m){
        if(n>=arr.length||m>=arr[0].length)return 0;
        if(arr[n][m]=='*') return 0;
         if(n==arr.length-1&&m==arr[0].length-1) return 1;
        if(dp[n][m]!=-1) return dp[n][m];
        long a= Solve(arr,n+1,m);
        long b= Solve(arr,n,m+1);
        return dp[n][m]=(a+b)%mod;
    }
    public static long Solve2(char arr[][],int n){
        for(int i=n;i>=1;i--){
            for(int j=n;j>=1;j--){
                if(arr[i-1][j-1]=='*'){
                    dp[i][j]=0;
                    continue;
                }
                if(i==n&&j==n){
                    dp[i][j]=1;
                    continue;
                }
                dp[i][j]=(
                    ((i+1)>n?0:dp[i+1][j])+
                    ((j+1)>n?0:dp[i][j+1]))%mod;
            }
            
        }
        return dp[1][1];
    }
}