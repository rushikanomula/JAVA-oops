import java.util.*;
public class maxdiff{
    public static void main(String[]s){
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int [] a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        int d=0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(Math.abs(a[j]-a[i])>d){
                    d=Math.abs(a[j]-a[i]);
                }
            }
        }
        System.out.println(d);
    }
}