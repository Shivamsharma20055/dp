import java.util.*;
class minimizingcoins {
    static int dp[]=new int[1000001];
    static int mod=1000000007;
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int x=s.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=s.nextInt();
        }
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[0]=0;
        Solve(x,arr);
        System.out.println(dp[x]);
    }
    public static int Solve(int x,int arr[]){
        for(int n=1;n<=x;n++){
            for(int i=0;i<arr.length;i++){
                if(arr[i]>n||dp[n-arr[i]]==Integer.MAX_VALUE)  continue;
                dp[n]=Math.min(dp[n],dp[n-arr[i]]+1);
                
            }
        }
        if(dp[x]==Integer.MAX_VALUE){
            return dp[x]=-1;
    }
    return dp[x];
    }

}