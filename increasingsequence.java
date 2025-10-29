import java.util.*;
class increasingsequence {
    static int dp[];
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=s.nextInt();
        }
        dp=new int[n+1];
        System.out.println(Solve(arr,n));
    }
    public static int Solve(int arr[],int n){
        for(int i=1;i<=n;i++){
            dp[i]=1;
            for(int prev=i-1;prev>0;prev--){
                if(arr[i-1]>arr[prev-1]){
                    dp[i]=Math.max(dp[i],1+dp[prev]);
                    
                }
            }
            
            
        }
        int ans=0;
       for(int i=0;i<n+1;i++){
           ans=Math.max(ans,dp[i]);
           
       }
       return ans;
    }
}