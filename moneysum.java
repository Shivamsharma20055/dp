import java.util.*;
class moneysum {
    static boolean dp[][];
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int arr[]=new int[n];
        int sum=0;
        for(int i=0;i<n;i++){
            arr[i]=s.nextInt();
            sum+=arr[i];
        }
        dp=new boolean[n+1][sum+1];
        for(int i=0;i<=n;i++){
            dp[i][0]=true;
        }
        Solve(arr,n,sum);
       
    }
    public static void Solve(int arr[],int n,int sum){
      for(int coin=1;coin<=n;coin++){
        for(int j=1;j<=sum;j++){
            
            if(j<arr[coin-1]){
                dp[coin][j]=dp[coin-1][j];
            }
            else{
                dp[coin][j]=dp[coin-1][j]||dp[coin-1][j-arr[coin-1]];
            }
        }
      }
        List<Integer>list=new ArrayList<>();
        for(int i=1;i<=sum;i++){
            if(dp[n][i]){
                list.add(i);
            }
        }
        System.out.println(list.size());
        for(int i=0;i<list.size();i++){
            System.out.print(list.get(i)+" ");
        }
    }
}