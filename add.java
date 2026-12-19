
import java.util.Arrays;
import java.util.Scanner;

class add{


    static int[] addition(int[] a){
        int sum=0;
        for (int i = 0; i < a.length; i++) {
            a[i]+=sum;
            sum=a[i];
            
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr[];
        try {
            if(n>0)
            {
                arr = new int[n];

            }
            else{
                throw new IllegalArgumentException();
            }
            for (int i = 0; i < arr.length; i++) {
                arr[i]=sc.nextInt();
            }
            System.out.println(Arrays.toString(addition(arr)));
            
            }

        catch (Exception e){
            System.out.println("invlid");
        }
    }
}
