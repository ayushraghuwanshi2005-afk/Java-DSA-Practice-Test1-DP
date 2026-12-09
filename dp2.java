package test;

public class test2 {
    public static int UniquePath(int n ,int[] blocked){
        int dp[] = new int[n+1];
        dp[0]=1;

        for(int i=1;i<=n;i++){

            int found=0;
            for(int j=0;j<blocked.length;j++){
                if(i==blocked[j]){
                    found =1;
                    break;
                }
            }if(found ==1){
                dp[i]=0;
            }else{
                if(i==1){
                    dp[i] = dp[i-1];
                }else if(i==2) {
                    dp[i] = dp[i-1]+dp[i-2];
                }else{
                    dp[i]= dp[i-1]+dp[i-2]+dp[i-3];
                }
            }

        }
        return dp[n];
    }

    public static void main(String[] args){
        int n=6;
        int blocked[]={2, 5};
        int result=UniquePath(n,blocked);
        System.out.println("Total Ways:"+result);


    }
}
