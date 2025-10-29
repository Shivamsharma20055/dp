import java.util.*;
class twosets {
    static int dp[][];
    static int mod=1000000007;
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int arr[]=new int[n];
        int sum=0;
        for(int i=0;i<n;i++){
            arr[i]=i+1;
            sum+=arr[i];
        }
        if(sum%2!=0){
            System.out.println("0");
            return;
        }
        sum/=2;
        dp=new int[n+1][sum+1];
        for(int i=0;i<=n;i++){
            dp[i][0]=1;
        }
        Solve(arr,n,sum);
       
    }
    public static void Solve(int arr[],int n,int sum){
      for(int coin=1;coin<=n;coin++){
        for(int j=1;j<=sum;j++){
            
            if(j<arr[coin-1]){
                dp[coin][j]=(dp[coin][j]+dp[coin-1][j])%mod;
            }
            else{
                dp[coin][j]=(dp[coin][j]+dp[coin-1][j]+dp[coin-1][j-arr[coin-1]])%mod;
            }
        }
      }
      long inv2 = (mod + 1) / 2; 
        System.out.println((dp[n][sum] * inv2) % mod); 
        
    }
}