
class Product {
    double price;
    String category;
    String name;
    int pid;
    boolean damaged;
    boolean expired;

    Product(String name, String category, double price, int pid) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.pid = pid;
        this.damaged = false;
        this.expired = false;
    }

    Product(String name, String category, double price, int pid, boolean damaged, boolean expired) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.pid = pid;
        this.damaged = damaged;
        this.expired = expired;
    }
}

class Order {
    int orderId;
    Customer customer;
    Product[] products;
    int productCount;
    double totalAmount;
    String status;
    int daysAfterDelivery;

    Order(int orderId, Customer customer, Product[] cart, int cartIndex) {
        this.orderId = orderId;
        this.customer = customer;
        this.products = new Product[100];
        this.productCount = cartIndex;
        this.totalAmount = 0;
        this.status = "PLACED";
        this.daysAfterDelivery = 0;
        for (int i = 0; i < cartIndex; i++) {
            products[i] = cart[i];
            totalAmount += products[i].price;
        }
    }

    void deliver() {
        if (status.equals("CANCELLED")) {
            System.out.println("Cancelled order cannot be delivered.");
            return;
        }
        if (status.equals("RETURNED")) {
            System.out.println("Returned order cannot be delivered.");
            return;
        }
        if (status.equals("DELIVERED")) {
            System.out.println("Order is already delivered.");
            return;
        }
        status = "DELIVERED";
        daysAfterDelivery = 0;
        System.out.println("Order " + orderId + " has been delivered.");
        checkDamagedOrExpiredProducts();
    }

    void cancel() {
        if (status.equals("DELIVERED")) {
            System.out.println("Order cannot be cancelled after delivery.");
            return;
        }
        if (status.equals("CANCELLED")) {
            System.out.println("Order is already cancelled.");
            return;
        }
        if (status.equals("RETURNED")) {
            System.out.println("Returned order cannot be cancelled.");
            return;
        }
        status = "CANCELLED";
        System.out.println("Order " + orderId + " has been cancelled.");
    }

    void returnOrder(int daysPassed) {
        if (!status.equals("DELIVERED")) {
            System.out.println("Only delivered orders can be returned.");
            return;
        }
        daysAfterDelivery = daysPassed;
        if (daysAfterDelivery <= 15) {
            status = "RETURNED";
            System.out.println("Order " + orderId + " has been returned.");
        } else {
            System.out.println("Return period of 15 days has expired.");
        }
    }

    void checkDamagedOrExpiredProducts() {
        boolean badProductFound = false;
        for (int i = 0; i < productCount; i++) {
            if (products[i].damaged || products[i].expired) {
                badProductFound = true;
                System.out.println(
                        "Damaged or expired product found: " +
                                products[i].name);
            }
        }
        if (badProductFound) {
            customer.giveFreeProduct();
        }
    }

    void displayOrderDetails() {
        System.out.println("\nOrder ID: " + orderId);
        System.out.println("Customer: " + customer.name);
        System.out.println("Phone Number: " + customer.phoneNo);
        System.out.println("Status: " + status);
        System.out.println("Products:");
        for (int i = 0; i < productCount; i++) {
            System.out.println(
                    products[i].name +
                            "  " +
                            products[i].category +
                            "  " +
                            products[i].price);
        }
        System.out.println("Total Amount: " + totalAmount);
    }
}

public class Customer {
    String name;
    String phoneNo;
    Product[] cart;
    int cartIndex;
    Order[] orders;
    int orderCount;
    int successfulOrderCount;
    String membership;
    Product[] freeProducts;
    int freeProductCount;

    Customer(String name, String phoneNo) {
        this.name = name;
        this.phoneNo = phoneNo;
        cart = new Product[100];
        cartIndex = 0;
        orders = new Order[100];
        orderCount = 0;
        successfulOrderCount = 0;
        membership = "Regular";
        freeProducts = new Product[100];
        freeProductCount = 0;
    }

    void add(Product product) {
        if (cartIndex >= cart.length) {
            System.out.println("Cart is full.");
            return;
        }
        cart[cartIndex] = product;
        cartIndex++;
        System.out.println(product.name + " added to cart.");
    }

    void delete(Product product) {
        for (int i = 0; i < cartIndex; i++) {
            if (cart[i].pid == product.pid) {
                for (int j = i; j < cartIndex - 1; j++) {
                    cart[j] = cart[j + 1];
                }
                cart[cartIndex - 1] = null;
                cartIndex--;
                System.out.println(product.name + " removed from cart.");
                return;
            }
        }
        System.out.println("Product not found in cart.");
    }

    void viewCart() {
        if (cartIndex == 0) {
            System.out.println("Cart is empty.");
            return;
        }
        System.out.println("\nCart Details:");
        for (int i = 0; i < cartIndex; i++) {
            System.out.println(
                    cart[i].name +
                            "  " +
                            cart[i].category +
                            "  " +
                            cart[i].price);
        }
    }

    double calculateTotal() {
        double total = 0;
        for (int i = 0; i < cartIndex; i++) {
            total += cart[i].price;
        }
        return total;
    }

    void checkOut(int orderId) {
        if (cartIndex == 0) {
            System.out.println("Cart is empty.");
            return;
        }
        double total = calculateTotal();
        System.out.println("\nCustomer: " + name);
        System.out.println("Total Bill: `" + total);
        System.out.println("Payment successful.");
        Order order = new Order(
                orderId,
                this,
                cart,
                cartIndex);
        orders[orderCount] = order;
        orderCount++;
        successfulOrderCount++;
        updateMembership();
        System.out.println(
                "Order " + orderId +
                        " created successfully.");
        cart = new Product[100];
        cartIndex = 0;
        System.out.println("Cart is now empty.");
    }

    void updateMembership() {
        if (successfulOrderCount >= 20) {
            membership = "Gold";
        } else if (successfulOrderCount >= 10) {
            membership = "Silver";
        } else {
            membership = "Regular";
        }
    }

    void giveFreeProduct() {
        Product freeProduct = new Product(
                "Complimentary Product",
                "Free Gift",
                0,
                10000 + freeProductCount);
        freeProducts[freeProductCount] = freeProduct;
        freeProductCount++;
        System.out.println(
                "A free product has been given to " +
                        name +
                        " because a damaged or expired product was delivered.");
    }

    void displayCustomerDetails() {
        System.out.println("\nCustomer Name: " + name);
        System.out.println("Phone Number: " + phoneNo);
        System.out.println("Number of Orders: " + orderCount);
        System.out.println("Membership: " + membership);
        System.out.println("\nOrder Details:");
        if (orderCount == 0) {
            System.out.println("No orders found.");
        }
        for (int i = 0; i < orderCount; i++) {
            System.out.println(
                    "Order ID: " + orders[i].orderId +
                            "  Status: " + orders[i].status +
                            "  Amount: " + orders[i].totalAmount);
        }
        System.out.println("\nFree Products Received: " + freeProductCount);
        for (int i = 0; i < freeProductCount; i++) {
            System.out.println(freeProducts[i].name);
        }
    }

    static Customer getHighestBuyer(Customer[] customers) {
        Customer highestBuyer = null;
        int highestOrders = -1;
        for (int i = 0; i < customers.length; i++) {
            if (customers[i] != null) {
                if (customers[i].successfulOrderCount > highestOrders) {
                    highestOrders = customers[i].successfulOrderCount;
                    highestBuyer = customers[i];
                }
            }
        }
        return highestBuyer;
    }

    public static void main(String[] args) {
        Product p1 = new Product(
                "Mouse",
                "Electronics",
                500,
                101);
        Product p2 = new Product(
                "Keyboard",
                "Electronics",
                1200,
                102);
        Product p3 = new Product(
                "Headphones",
                "Electronics",
                2500,
                103);
        Product p4 = new Product(
                "Laptop Stand",
                "Accessories",
                1500,
                104);
        Product damagedProduct = new Product(
                "Damaged Phone",
                "Electronics",
                5000,
                105,
                true,
                false);
        Customer customer1 = new Customer(
                "ABC",
                "9999999999");
        Customer customer2 = new Customer(
                "XYZ",
                "8888888888");
        customer1.add(p1);
        customer1.add(p2);
        customer1.add(p3);
        customer1.add(p4);
        customer1.viewCart();
        System.out.println(
                "\nCart Total: " +
                        customer1.calculateTotal());
        customer1.delete(p1);
        customer1.viewCart();
        customer1.checkOut(1001);
        customer1.orders[0].displayOrderDetails();
        customer1.orders[0].cancel();
        customer1.orders[0].deliver();
        customer1.orders[0].cancel();
        customer1.orders[0].returnOrder(10);
        customer1.add(damagedProduct);
        customer1.checkOut(1002);
        customer1.orders[1].deliver();
        for (int i = 0; i < 8; i++) {
            customer1.add(p1);
            customer1.checkOut(2000 + i);
        }
        customer1.displayCustomerDetails();
        customer2.add(p2);
        customer2.checkOut(3001);
        customer2.add(p3);
        customer2.checkOut(3002);
        Customer[] customers = {
                customer1,
                customer2
        };
        Customer highestBuyer = Customer.getHighestBuyer(customers);
        System.out.println("\nHighest Buyer:");
        System.out.println(
                highestBuyer.name +
                        " with " +
                        highestBuyer.successfulOrderCount +
                        " orders.");
    }
}