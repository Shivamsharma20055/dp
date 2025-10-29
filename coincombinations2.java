import java.util.*;
class coincombinations2 {
    static long dp[]=new long[1000001];
    static int mod=1000000007;
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int x=s.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=s.nextInt();
        }
        dp[0]=1;
        System.out.println(Solve(x,arr));
        
    }
    public static long Solve(int x,int arr[]){
        for(int i=0;i<arr.length;i++){
            for(int sum=arr[i];sum<=x;sum++){
             dp[sum]+=dp[sum-arr[i]];
               if(dp[sum]>=mod) dp[sum]-=mod;
                
            }
        }
        return dp[x];
       
    }
}