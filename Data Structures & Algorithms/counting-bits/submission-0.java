class Solution {
    public int[] countBits(int n) {
        int[] ans= new int[n+1];
for(int i=0;i<=n;i++){
    int nu=i;
    int c=0;
    while(nu!=0){
        c+=nu%2;
        nu=nu/2;
    }
    ans[i]=c;
}
return ans;
    }
}
