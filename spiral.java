import java.util.*;
class spiral{
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n=sc.nextInt();
    int [][] a=new int[n][n];
    int rb=0;
    int re=n-1;
    int cb=0;
    int ce=n-1;
    while(rb<=re && cb<=ce){
        for(int i=cb;i<=ce;i++){
            a[rb][i]=sc.nextInt();
        }
        rb++;
        for(int i=rb;i<=re;i++){
            a[i][ce]=sc.nextInt();
        }
        ce--;
        if(rb<=re){
            for(int j=ce;j>=cb;j--){
                a[re][j]=sc.nextInt();
            }
        }
        re--;
        if(cb<=ce){
        for(int j=re;j>=rb;j--){
            a[j][cb]=sc.nextInt();
        }
    }
    cb++;

    }



    for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            System.out.print(a[i][j]+" ");
        }
        System.out.println();
    }
}
}