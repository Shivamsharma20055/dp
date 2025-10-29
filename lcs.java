import java.util.*;
class lcs {
    static int dp[][];
    static List<Integer>list=new ArrayList<>();
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int m=s.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=s.nextInt();
        }
        int arr2[]=new int[m];
        for(int i=0;i<m;i++){
            arr2[i]=s.nextInt();
        }
        dp=new int[n+1][m+1];
        System.out.println(Solve2(arr,arr2,n+1,m+1));
        print(arr,arr2,n,m);
       
    }
    public static int Solve(int arr[],int arr2[],int i,int j){
        if(i>=arr.length||j>=arr2.length) return 0;
        if(arr[i]==arr2[j]){
            return 1+Solve(arr,arr2,i+1,j+1);
            
        }
        else{
          int l=  Solve(arr,arr2,i+1,j);
          int r=  Solve(arr,arr2,i,j+1);
         return Math.max(l,r);
            
        }
    }
    public static int Solve2(int arr[],int arr2[],int n,int m){
        for(int i=1;i<n;i++){
            for(int j=1;j<m;j++){
                if(arr[i-1]==arr2[j-1]){
                    dp[i][j]=1+dp[i-1][j-1];
                }
                else{
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        return dp[n-1][m-1];
        
    }
    public static void print(int arr[],int arr2[],int n,int m){
        int i=n;
        int j=m;
            while(i>0&&j>0){
                if(arr[i-1]==arr2[j-1]){
                    list.add(arr[i-1]);
                    i--;
                    j--;
                }
                else{
                    if(dp[i-1][j]>dp[i][j-1]){
                        i--;
                        
                    }
                    else{
                        j--;
                    }
                    
                }
            }
            Collections.reverse(list);
            for( i=0;i<list.size();i++){
                System.out.println(list.get(i));
            }
    }
}