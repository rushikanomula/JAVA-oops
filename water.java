class water{
  static  int maxwater(int[] arr,int n){
        int res=0;
        for(int i=0;i<n;i++){
            int l=arr[i];
            for(int j=0;j<i;j++){
                l=Math.max(l,arr[j]);
            }
            int r=arr[i];
            for(int j=i+1;j<n;j++){
                r=Math.max(r,arr[j]);
            }
            res+=Math.min(l,r)-arr[i];
            
        }
        return res;
    }
    public static void main(String[] args) {
        int[] arr={3,0,0,2,0,4};
        int n=arr.length;
        System.out.println("Maximum water that can be accumulated is "+new water().maxwater(arr,n));
    }
}