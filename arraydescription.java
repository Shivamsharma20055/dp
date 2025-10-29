import java.util.*;
class arraydescription  {
    static long dp[][]=new long[100001][102];
    static int arr[];
    static int n;
    static int m;
    static int mod=1000000007;
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
         n=s.nextInt();
         m=s.nextInt();
        arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=s.nextInt();
        }
        // for(long rows[]:dp){
        //     Arrays.fill(rows,-1);
        // }
        System.out.println(Solve2());
    
    }
    public static long Solve(int i,int prev){
        if(i>=n) return 1;
        long ways=0;
        if(prev!=-1&&dp[i][prev]!=-1) return dp[i][prev];
        if(arr[i]==0){
            for(int j=1;j<=m;j++){
                if(prev==-1||Math.abs(j-prev)<=1){
                   ways= (ways+Solve(i+1,j))%mod;
                }
            }
            
        }
        else{
            if(prev==-1||Math.abs(arr[i]-prev)<=1){
              ways=  (ways+Solve(i+1,arr[i]))%mod;
            }
        }
        if(prev!=-1) dp[i][prev]=ways;
        return ways;
        
    }
    public static long Solve2(){
        if(arr[0]!=0){
            dp[0][arr[0]]=1;
        }
        else{
        for(int i=1;i<=m;i++){
            dp[0][i]=1;
        }
        }
        for(int i=1;i<n;i++){
            for(int j=1;j<=m;j++){
                if(arr[i]==0){
                    dp[i][j]=(dp[i][j]+dp[i-1][j-1]+dp[i-1][j]+dp[i-1][j+1])%mod;
                }
                else{
                    int x=arr[i];
                    dp[i][x]=(dp[i-1][x-1]+dp[i-1][x]+dp[i-1][x+1])%mod;
                }
                
            }
        }
        long ans=0;
        for(int i=0;i<=m;i++){
            ans=(ans+dp[n-1][i])%mod;
        }
        return ans;
    }
}