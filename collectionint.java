
import java.util.*;
import java.util.stream.*;
import java.util.stream.Collectors;

class Product {
    int productId;
    String productName;
    String category;
    double price;
    int quantity;

    Product(int productId, String productName, String category,
            double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }
}

class Customer {
    int customerId;
    String customerName;
    List<Product> products = new ArrayList<>();

    Customer(int customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
    }
}

class collectionint {

    static Map<Integer, Customer> c = new HashMap<>();

    static void cadd(int id, Customer cust) {
        if (c.containsKey(id)) {
            System.out.println("Customer ID already exists");
        } else {
            c.put(id, cust);
            System.out.println("Customer registered successfully");
        }
    }

    static void getc(int id) {
        if (!c.containsKey(id)) {
            System.out.println("Customer not found.");
        } else {
            Customer ci = c.get(id);
            System.out.println(ci.customerName);

            for (Product p : ci.products) {
                System.out.println(p.productId + " " + p.productName);
            }
        }
    }

    static void addp(int id, int pid, String name, String category,
                     double price, int qty) {

        if (!c.containsKey(id)) {
            System.out.println("Customer not found");
            return;
        }

        Customer ci = c.get(id);

        if (ci.products.stream().anyMatch(p -> p.productId == pid)) {
            System.out.println("Product already exists.");
        } else {
            ci.products.add(new Product(pid, name, category, price, qty));
            System.out.println("Product added");
        }
    }

    static void updateprod(int id, int pid, int qty) {
        if (!c.containsKey(id)) {
            System.out.println("Customer not found");
            return;
        }

        Customer ci = c.get(id);

        if (ci.products.stream().anyMatch(p -> p.productId == pid)) {
            if (qty > 0) {
                for (Product p : ci.products) {
                    if (p.productId == pid) {
                        p.quantity = qty;
                    }
                }
                System.out.println("Updated");
            } else {
                System.out.println("Invalid quantity");
            }
        } else {
            System.out.println("Product not found");
        }
    }

    static void rmvp(int id, int pid) {
        if (!c.containsKey(id)) {
            System.out.println("Customer not found");
            return;
        }

        Customer ci = c.get(id);

        if (ci.products.stream().anyMatch(p -> p.productId == pid)) {
            ci.products.removeIf(p -> p.productId == pid);
            System.out.println(ci.customerName + " product removed successfully.");
        } else {
            System.out.println("Product not found");
        }
    }

    static void rmvc(int id) {
        if (c.containsKey(id)) {
            c.remove(id);
            System.out.println("Customer removed");
        } else {
            System.out.println("Customer not found");
        }
    }

    static void mapinfo() {
        System.out.println(c.size() + " " + c.keySet() + " " + c.isEmpty());
    }

    public static void main(String[] args) {

        c.put(101, new Customer(101, "Ravi"));
        c.put(102, new Customer(102, "Anil"));
        c.put(103, new Customer(103, "Priya"));

        c.get(101).products.add(new Product(201, "Keyboard", "Electronics", 1000, 2));
        c.get(101).products.add(new Product(202, "Mouse", "Electronics", 500, 1));

        c.get(102).products.add(new Product(202, "Mouse", "Electronics", 500, 3));
        c.get(102).products.add(new Product(203, "Headphones", "Accessories", 2000, 1));

        c.get(103).products.add(new Product(201, "Keyboard", "Electronics", 1000, 1));
        c.get(103).products.add(new Product(204, "Monitor", "Electronics", 8000, 1));

        cadd(104, new Customer(104, "Sneha"));
        cadd(104, new Customer(104, "Sneha"));
        cadd(103, new Customer(103, "Priya"));

        getc(101);

        addp(101, 201, "Keyboard", "Electronics", 1000, 1);
        addp(102, 201, "Keyboard", "Electronics", 1000, 1);
        addp(101, 201, "Keyboard", "Electronics", 1000, 1);

        updateprod(101, 202, 2);

        rmvp(101, 201);

        rmvc(101);

        mapinfo();

System.out.println(c.values().stream().map(c->c.customerName).collect(Collectors.toList()));

        System.out.println(c.values().stream()
            .flatMap(cust -> cust.products.stream()).map(p->p.productName)
            .collect(Collectors.toList()));

System.out.println(c.values().stream().flatMap(l->l.products.stream()).mapToDouble(p->p.quantity*p.price).sum());

Map<Integer, Double> customerTotals = c.values().stream().collect(Collectors.toMap(c->c.customerId,c ->c.products.stream().mapToDouble(p->p.quantity*p.price).sum()));
customerTotals.forEach((id,value)->System.out.println(id + "     " +value));

System.out.println(c.values().stream().flatMap(l->l.products.stream()).mapToDouble(p->p.quantity*p.price).max());

Optional<Customer> top= c.values().stream().max(Comparator.comparingDouble(c -> c.products.stream().mapToDouble(p->p.quantity*p.price).sum()));
if(top.isPresent()){
Customer c =top.get();
System.out.println("Customer ID: " + c.customerId);
                System.out.println("Customer Name: " + c.customerName);
                System.out.println("Total Cart Value: " + c.products.stream().mapToDouble(p->p.quantity*p.price).sum());
}

Map<Integer, Integer> productQuantities = c.values().stream().flatMap(c->c.products.stream()).collect(Collectors.groupingBy(p->p.productId,Collectors.summingInt(p->p.quantity)));

productQuantities.forEach((id, qty) -> System.out.println(id + " = " + qty));

Map<String, Double> categoryTotals = c.values().stream().flatMap(c->c.products.stream()).collect(Collectors.groupingBy(p->p.category,Collectors.summingDouble(p->p.price*p.quantity)));

categoryTotals.forEach((id, qty) -> System.out.println(id + " = " + qty));

System.out.println(c.values().stream().anyMatch(c -> c.products.isEmpty()));
System.out.println(c.values().stream().flatMap(c->c.products.stream()).anyMatch(p ->p.quantity>0));
System.out.println(c.values().stream().flatMap(c->c.products.stream()).anyMatch(p ->p.quantity>10000));





    }
}
