
import java.util.Date;
class order{
    int orderid;
    product[] p;
    String status;
    String date;
    coust c;
    String delivered;
    
    Date assignedDate;
    Date deliveryDate;

    order(coust c,product[] p) {

        this.c=c;
        this.p=p;
        orderid=(int)Math.random();
        this.assignedDate = new Date();



    }

    void cancel()
    {
        if(isDelivered()==true){
        System.out.println("CANCELED");
        status="Cancel";}

        else{
            System.out.println("cant canelll");
        }
    }



    void view(){
        for(product p:p){
            if (p != null) {
        System.out.println(p.pname);
    }

        }


    
    }
    boolean isDelivered() {
        Date presentDate = new Date();
        return assignedDate.before(presentDate) && presentDate.before(deliveryDate);
    }


    
}