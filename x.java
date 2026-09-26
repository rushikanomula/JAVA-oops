class x{
class Product{
    String prod_name; 
    int prod_id; 
    int prod_price; 
    int quantity ; 
    
    void display(){
        System.out.println("Product Name " + prod_name) ;
        System.out.println("Product ID: " + prod_id) ; 
        System.out.println("Product Price: " + prod_price);
        System.out.println("Quantity " + quantity) ; 
    }
}


class Order{
    int order_id ;
    Product product ;
    int total_price ;
    
    Order(Product product, int total_price){
        this.order_id = (int)(Math.random() * 10000) ;
        this.product = product ;
        this.total_price = total_price ;
    }
    void displayOrder(){
        System.out.println("ORDER CREATED ") ;
        System.out.println("Order ID: " + order_id) ;
        System.out.println("Product: " + product.prod_name) ;
        System.out.println("Order Total: Rs. " + total_price) ;
        System.out.println("END ORDER") ;
    }
}

class Cart{
    Product product ; 
    int total_price ; 

    void addProduct(Product product){
        this.product = product ; 
        this.total_price += product.prod_price * product.quantity ;

    }
    Order checkout(){
        System.out.println("Checkout - Total price: Rs. " + total_price) ;
        Order order = new Order(product, total_price) ;
        total_price = 0 ;
        product = null ;
        return order ;
    }
}

class Customer{
    String name ; 
    Cart cart = new Cart() ; 
    void addtoCart(Product product){
        cart.addProduct(product) ; 

    }
    void checkout(){
        Order order = cart.checkout() ;
        order.displayOrder() ;
    }

    

}
class Products{
    public static void main(String[] args){
        Product[] products = new Product[2] ;
        products[0] = new Product() ; 
        products[0].prod_name = "ROM" ; 
        products[0].prod_id = 101 ; 
        products[0].prod_price = 1000 ;
        products[0].quantity = 1  ; 
        products[1] = new Product() ; 
        products[1].prod_name = "Raj" ;
        products[1].prod_id = 102 ; 
        products[1].prod_price = 2000 ; 
        products[1].quantity = 2 ; 
        products[0].display() ;
        products[1].display() ; 
        Cart cart = new Cart() ; 
        Customer customer = new Customer() ; 
        customer.name = "Raja" ; 
        customer.cart = cart ; 
        customer.addtoCart(products[0]) ;
        customer.addtoCart(products[1]) ; 
        customer.checkout() ;
    }
}
}