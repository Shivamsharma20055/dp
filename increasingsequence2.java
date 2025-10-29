import java.util.*;
class increasingsequence2 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=s.nextInt();
        }
        System.out.println(Solve(arr,n));
    }
    public static int Solve(int arr[],int n){
        ArrayList<Integer>list=new ArrayList<>(n);
        for(int i=0;i<n;i++){
            if(list.isEmpty()) list.add(arr[i]);
            else{
                int ans=lowerBound(list,arr[i]);
                if(ans==list.size()) list.add(arr[i]);
                 else list.set(ans,arr[i]);
            }
        }
        return list.size();
        
    }
    public static int lowerBound(List<Integer>list,int x){
        int l=0;
        int r=list.size()-1;
        int ans=list.size();
        while(l<=r){
            int mid=(l+r)/2;
            if(list.get(mid)>=x){
                ans=mid;
                r=mid-1;
            }
            else{
                l=mid+1;
            }
            
        }
        return ans;
    }
}