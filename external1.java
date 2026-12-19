import java.util.*;
class external1{

    public static void main(String[]s){
        Scanner sc = new Scanner(System.in);
        String n=sc.next();
        int l =n.length();
        String s1 = n.charAt(0)+""+n.charAt(l-1);
        int n1=Integer.parseInt(n);
        int n2=Integer.parseInt(s1);
        if(l>=3){
            if(n1%n2==0){
                System.out.println("yes");
            }
            else{
                System.out.println("no");
            }
        }
        else{
            System.out.println("no");
        }



    }
}