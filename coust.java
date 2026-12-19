
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class coust{

    int cid;
    String name;
    product[] cart;
    int ci=0;
    ArrayList<order> orderhist=new ArrayList<order>();;
    

    coust(int cid, String name) {
        this.cid = cid;
        this.name = name;
        cart= new product[100];
        ArrayList<order> order = new ArrayList<order>();
    }

    void add(product p){
        if (cart==null){
            cart=new product[100];
        }
        cart[ci]=p;
        ci++;
    }

    void del(product p){
        for(int i=0;i<ci;i++){
            if(cart[i].pname == cart[i].pname &&  p.pid==cart[i].pid)
            {
                int di=i;
                while (di<ci) {
                    cart[di]=cart[di+1]; 
                    
                }
            }
        }


    }

    void display(){
        for(int i=0;i<ci;i++) {
            
            System.out.println(cart[i].pid+" "+cart[i].price+" "+cart[i].pname);
            
        }
    }

    int totalVal(){

        int total=0;
        for (int i=0;i<ci;i++) {
            total=cart[i].price+total;
        }

        return total;

    }

    void checkout(){
        display();
        System.out.println("CHECKED OUT");
        System.out.println(totalVal());
        place();
        this.cart=null;


    }

    order place(){
        
        order o=new order(this,cart);
        this.orderhist = new ArrayList<order>();
        this.orderhist.add(o);
        return o;

    }

         void freeProduct() {
        if (ci >= 10) {
            product p = new product((int) Math.random(), "Free Product", (int) Math.random());
            cart[ci] = p;
            ci++;
        }}

    public static void main(String[] args) {
        coust c1=new coust(12, "Bhav");

        product p1=new product(12,"apple",22);
        product p2=new product(1,"can",33);
        product p3=new product(2,"ban",44);
        product p4=new product(3,"waw",55);

        c1.add(p1);
        c1.display();
        c1.add(p3);
        c1.display();
        System.out.println(c1.totalVal()); 

        order x = c1.place();
        x.view();
        x.cancel();

        
    }
    int x[]= {1,2,3,4,5};
    int[]  xi=new int[5];
    xi[0]=1;

    try{}
    catch(Inp)
    





    
}