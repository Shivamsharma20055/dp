import java.util.*;
class dicecombinations2 {
    static long dp[]=new long[1000001];
    static int mod=1000000007;
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        dp[0]=1;
        Solve(n);
        System.out.println(dp[n]);
    }
    public static long Solve(int n){
        for(int i=1;i<=n;i++){
            for(int x=1;x<=6;x++){
                if(x>i){
                    break;
                }
                dp[i]=(dp[i]+dp[i-x])%mod;
            }
        }
        return dp[n];
    }

}