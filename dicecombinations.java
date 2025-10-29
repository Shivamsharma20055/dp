import java.util.*;
class dicecombinations {
    static long dp[]=new long[1000001];
    static int mod=1000000007;
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        Arrays.fill(dp,-1);
        dp[0]=1;
        int n=s.nextInt();
        Solve(n);
        System.out.println(dp[n]);
    }
    public static long Solve(int i){
        if(i==0){
            return 1;
        }
        if(dp[i]!=-1){
           return dp[i];
        }
        long ways=0;
        for(int x=1;x<=6;x++){
            if(x>i){
                break;
            }
            ways=(ways+Solve(i-x))%mod;
        }
        return dp[i]=ways;
        
        
    }

}