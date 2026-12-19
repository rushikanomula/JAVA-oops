import java.util.*;
class cricket{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("has he played for india?");
    char c1 =sc.next().charAt(0);
    System.out.println("has he played for IPL?");
    char c2=sc.next().charAt(0);
    float amount = 0.0f; 
    if(c1=='y'){
        System.out.println("enter no. of testmatches and odi and mom");
        int test=sc.nextInt();
        int odi=sc.nextInt();
        int mom=sc.nextInt();
        if(test>10 && odi>100){
            amount+=50000;
        }
        else if(test>10){
            amount+=25000;
        }
        else if(odi>100){
            amount+=15000;
        }
        else{
            amount+=10000;
        }

        amount+=amount*0.25f*mom;
        System.out.println("amount is "+amount);
        System.exit(100);
    }

    else if(c2=='y'){
        System.out.println("enter no. of  mom");
        int mom=sc.nextInt();
        amount+=8000;
        amount+=amount*0.25f*mom;
        System.out.println("amount is "+amount);
    }

    else{
        amount+=70000;
        System.out.println("amount is "+amount);
    }

    sc.close();



}
}