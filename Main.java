import java.util.ArrayList;
import java.util.List;

public class Main {

    static class Jewellery {
        protected String name;
        protected String type;
        protected double price;


        public Jewellery(String name, String type, double price) {
            this.name = name;
            this.type = type;
            this.price = price;
        }

        public void show() {
            System.out.println(name + type + price);
        }

        public String allinfo() {
            return name  + type + price;
        }
    }

    static class Ring extends Jewellery {
        private int size;

        public Ring(String name, String type, double price, int size) {
            super(name, type, price);
            this.size = size;
        }

        public void show() {
            System.out.println( name + type+ size + price);
        }
    }

    static class Necklace extends Jewellery {
        private String style;

        public Necklace(String name, String type, double price, String style) {
            super(name, type, price);
            this.style = style;
        }

        public void show() {
            
            System.out.println( name + type+ style + price);
        }
    }

    static class Earrings extends Jewellery {
        private String design;

        public Earrings(String name, String type, double price, String design) {
            super(name, type, price);
            this.design = design;
        }

        public void show() {
            System.out.println(name +  type+ design  + price);
        }
    }

    static class Customer {
        private String name;
        private String phone;
        private Cart cart;

        public Customer(String name, String phone) {
            this.name = name;
            this.phone = phone;
            cart = new Cart();
        }

        public void showCustomer() {
            System.out.println("Customer: " + name);
            System.out.println("Phone: " + phone);
        }

        public Cart getCart() {
            return cart;
        }

        public String getName() {
            return name;
        }
    }

    static class Cart {
        private List<Jewellery> items;

        public Cart() {
            items = new ArrayList<>();
        }

        public void add(Jewellery item) {
            items.add(item);
            System.out.println(item.name + " added to cart");
        }

        public void showCart() {
            System.out.println("\nCart");

            double total = 0;

            for (Jewellery item : items) {
                System.out.println(item.allinfo());
                total = total + item.price;
            }

            System.out.println("Total ==" + total);
        }
    }

    static class Order {
        private int orderNo;
        private Customer customer;
        private List<Jewellery> items;

        public Order(int orderNo, Customer customer) {
            this.orderNo = orderNo;
            this.customer = customer;
            items = new ArrayList<>();
        }

        public void add(Jewellery item) {
            items.add(item);
        }

        public void showOrder() {
            System.out.println("\nOrder No: " + orderNo);
            System.out.println("Customer: " + customer.getName());

            double total = 0;

            for (Jewellery item : items) {
                System.out.println(item.allinfo());
                total = total + item.price;
            }

            System.out.println("Amount: Rs." + total);
        }
    }

    static class JewelleryShop {
        private String name;
        private List<Jewellery> items;

        public JewelleryShop(String name) {
            this.name = name;
            items = new ArrayList<>();
        }

        public void add(Jewellery item) {
            items.add(item);
        }

        public void showItems() {
            System.out.println(name);

            for (Jewellery item : items) {
                item.show();
            }
        }

        public void search(String name) {
            System.out.println("Search " + name);

            for (Jewellery item : items) {
                if (item.name.toLowerCase().contains(name.toLowerCase())) {
                    item.show();
                }
            }
        }
    }

    public static void main(String[] args) {

        Ring ring = new Ring("Diamond Ring","Gold",55000,14);

        Necklace necklace = new Necklace(
                "Gold Necklace","22K Gold",80000,"Traditional");

        Earrings earrings = new Earrings("Pearl Earrings","Gold",25000,"Simple");

        Jewellery bracelet = new Jewellery("Gold Bracelet","22K Gold",40000);

        JewelleryShop shop = new JewelleryShop("Rubens Jewellery");

        shop.add(ring);
        shop.add(necklace);
        shop.add(earrings);
        shop.add(bracelet);

        shop.showItems();

        shop.search("Gold");

        Customer customer = new Customer("Rahul","9876543210");

        customer.showCustomer();

        Cart cart = customer.getCart();

        cart.add(ring);
        cart.add(earrings);

        cart.showCart();

        Order order = new Order(101, customer);

        order.add(ring);
        order.add(earrings);

        order.showOrder();
    }
}