class product{
    int pid;
    String pname;
    int price;
    
    void avai(int pd){
        int id=pd;
        if(pid==pd){
            System.out.println("AVAILABLE");
        }

        else
        {
            System.out.println("NOPEE");
        }

    }

    product(int id,String name,int price) {
        this.pid=id;
        this.pname=name;
        this.price=price;



    }

    
}

