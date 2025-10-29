import java.util.*;
import java.io.*;
class bookshop {
   static  int dp[][];
   static int mod=1000000007;
    public static void main(String[] args) throws IOException {
       BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // Read n and x
        String line;
        while ((line = br.readLine()) != null && line.trim().isEmpty()) {} // skip blanks
        String[] firstLine = line.trim().split("\\s+");
        int n = Integer.parseInt(firstLine[0]);
        int x = Integer.parseInt(firstLine[1]);

        // Read prices
        while ((line = br.readLine()) != null && line.trim().isEmpty()) {}
        String[] priceLine = line.trim().split("\\s+");
        int[] prices = new int[n];
        for (int i = 0; i < n; i++) prices[i] = Integer.parseInt(priceLine[i]);

        // Read pages
        while ((line = br.readLine()) != null && line.trim().isEmpty()) {}
        String[] pagesLine = line.trim().split("\\s+");
        int[] pages = new int[n];
        for (int i = 0; i < n; i++) pages[i] = Integer.parseInt(pagesLine[i]);
        dp=new int[n+1][x+1];
       Solve2(x,prices,pages,n);
       System.out.print(dp[n][x]);
    }
    public static long Solve (int x,int prices[],int pages[],int i){
        if(i>=prices.length) return 0;
        long a=0;
        long b=0;
        if(prices[i]<=x){
            a=pages[i]+Solve(x-prices[i],prices,pages,i+1);
            
        }
        b=Solve(x,prices,pages,i+1);
        return Math.max(a,b);
    }
    public static int Solve2(int x,int prices[],int pages[],int n){
        for(int i=1;i<n+1;i++){
            for(int j=1;j<x+1;j++){
                if(prices[i-1]<=j){
                    dp[i][j]=Math.max(dp[i-1][j],pages[i-1]+dp[i-1][j-prices[i-1]]);
                    
                }
                else{
                    dp[i][j]=dp[i-1][j];
                }
                
            }
            
        }
        return dp[n][x];
    }
}