import java.util.*;
class rectangelcutting {
    static int dp[][];
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int m=s.nextInt();
        dp=new int[n+1][m+1];
        // for(int rows[]:dp){
        //     Arrays.fill(rows,-1);
        // }
        System.out.println(Solve2(n,m));
    }
    public static int Solve(int a,int b){
        if(a==b) return 0;
        if(dp[a][b]!=-1) return dp[a][b];
        int h=Integer.MAX_VALUE;
        int v=Integer.MAX_VALUE;
        for(int i=1;i<a;i++){
            h=Math.min(h,1+Solve(a-i,b)+Solve(i,b));
        }
        for(int i=1;i<b;i++){
           v= Math.min(v,1+Solve(a,b-i)+Solve(a,i));
        }
        return dp[a][b]=Math.min(h,v);
    }
    public static int Solve2(int a,int b){
        for(int height=1;height<=a;height++){
            for(int width=1;width<=b;width++){
                if(height==width) dp[height][width]=0;
                else{
                    int ans=Integer.MAX_VALUE;
                    for(int i=1;i<height;i++){
                        ans=Math.min(ans,1+dp[height-i][width]+dp[i][width]);
                    }
                    for(int i=1;i<width;i++){
                        ans=Math.min(ans,1+dp[height][width-i]+dp[height][i]);
                    }
                    dp[height][width]=ans;
                }
                
            }
        }
        return dp[a][b];
    }
}