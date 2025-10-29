
import java.util.*;
import java.io.*;

class coincombinations1 {
    static long dp[]=new long[1000001];
    static int mod=1000000007;
    public static void main(String[] args)throws IOException {
           BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int x = Integer.parseInt(st.nextToken());
        int[] arr = new int[n];

        // ✅ if remaining tokens are already in same line
        int i = 0;
        while (st.hasMoreTokens() && i < n) {
            arr[i++] = Integer.parseInt(st.nextToken());
        }

        // ✅ if still not all read, read next lines
        while (i < n) {
            st = new StringTokenizer(br.readLine());
            while (st.hasMoreTokens() && i < n) {
                arr[i++] = Integer.parseInt(st.nextToken());
            }
        }
        Arrays.sort(arr);
        dp[0]=1;
        Solve(x,arr);
        System.out.println(dp[x]);
        
    }
    public static long Solve(int x,int arr[]){
       for (int n=1;n<=x;n++){
            int total=0;
            for(int i=0;i<arr.length;i++){
                if(arr[i]>n) break;
                total+=dp[n-arr[i]];
                if(total>=mod) total-=mod;
                
            }
            dp[n]=total;
        }
        return dp[x];
        
    }
}